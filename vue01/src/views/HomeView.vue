<script setup>
import {useRoute,useRouter} from 'vue-router'
import {ref, onMounted} from 'vue'
//获取商品列表
const categoryList = ref([])
const products = ref([])
const loading = ref(true)
const ProductsError = ref('')
//获取种类
const categoryEror = ref('')
const categoryId = ref('')
const productName = ref('')
const salePrice = ref('')
//添加商品
const getError = ref('')
const isAdding = ref(false)
const msg = ref('')
//修改价格
const editId = ref(null)
const editPrice = ref(0)
//进入编辑
const startEdit = (product) => {
  editId.value = product.productId
  editPrice.value = product.salePrice
}
//取消编辑
const cancelEdit = () => {
  editId.value = ''
  editPrice.value = ''
}
//获取物料
const materialLoading = ref(false)
const materialList = ref([])
const materialError = ref('')
const getMaterial = async () => {
  try{
    materialLoading.value = true
    materialError.value = ''
    const response = await fetch('/api/material/get')
    if(!response.ok) throw new Error(`HTTP ${response.status}:${response.statusText}`)
    materialList.value = await response.json()
  }catch(err){
    materialError.value = err.message
  }finally{
    materialLoading.value = false
  }
}
//获取列表
const fetchProducts = async () => {
  try{
    loading.value = true
    ProductsError.value = ''
    const response = await fetch('/api/product/show')
    if(!response.ok) throw new Error(`HTTP ${response.status}:${response.statusText}`)
    products.value = await response.json()
  }catch(err){
    ProductsError.value = err.message
  }finally{
    loading.value = false
  }
}
//获取种类
const fetchCategories = async () => {
  try{
    categoryEror.value = ''
    const res = await fetch('/api/productcategory/get')
    if(!res.ok) throw new Error(`HTTP ${res.status}:${res.statusText}`)
    categoryList.value = await res.json()
  }catch(err){
    categoryEror.value = err.message
  }
}
//添加商品
const addGoods = async () => {
  try{
    isAdding.value = true
    getError.value = ''
    const resp = await fetch('/api/product/add',{
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body:JSON.stringify({
      productName:productName.value,
      salePrice:Number(salePrice.value),
      categoryId:Number(categoryId.value),
      onlineStatus:0
    })
  })
  const text = await resp.text()
  if(resp.ok){
    msg.value = text
    productName.value = ''
    categoryId.value = ''
    salePrice.value = ''
  }else{
    msg.value = text
    throw new Error(`HTTP ${resp.status}:${resp.statusText}`)
  }
  }catch(err){
    getError.value = err.message
  }finally{
    isAdding.value = false
    fetchProducts()
  }
}

//修改价格
const confirmPrice = async (product) => {
  try{
    const response = await fetch('/api/product/price',{
      method:'PUT',
      headers: { 'Content-Type': 'application/json' },
      body:JSON.stringify({
        productId:product.productId,
        salePrice:Number(editPrice.value)
      })
    })
    const text = await response.text()
    if(response.ok){
      alert(text)
      editId.value = ''
      fetchProducts()
    }else{
      alert(text)
    }
  }catch(err){
    alert(err.message)
  }
}

//切换上下架状态
const editStatus = ref('')
const changeOnlineStatus =  async (product) => {
  editStatus.value= product.onlineStatus===1?0:1
  const actionText = editStatus.value === 1 ? "上架":"下架"
  if(!confirm(`确定要${actionText}${product.productName}吗？`)) return
  try{
  const response = await fetch('/api/product/status',{
    method:'PUT',
    headers: { 'Content-Type': 'application/json' },
    body:JSON.stringify({
      productId : product.productId,
      onlineStatus : Number(editStatus.value)
    })
  })
  const text = await response.text()
  if(response.ok){
    alert(text)
    editStatus.value=''
    fetchProducts()
  }else{
    alert(text)
  }
 }catch(err){
    alert(err.message)
 }
}
onMounted(()=>{
  fetchProducts()
  fetchCategories()
  getMaterial()
})
</script>

<template>
  <div class="container">
    <!-- 新增商品区域 -->
    <div class="card">
      <h3>新增商品</h3>
      <div class="form-row">
        <label>商品名称</label>
        <input placeholder="如:珍珠奶茶" v-model="productName">
      </div>
      <div class="form-row">
        <label>商品价格</label>
        <input type="number" step="0.01" placeholder="如:9.9" v-model="salePrice">
      </div>
      <div class="form-row">
        <label>商品分类</label>
        <select v-model="categoryId">
          <option value="">请选择商品分类</option>
          <option v-for="item in categoryList" :key="item.categoryId" :value="item.categoryId">{{ item.categoryName }}</option>
        </select>
      </div>
      <div class="form-btn">
        <button class="btn-primary" @click="addGoods" :disabled="isAdding || !productName || !salePrice || !categoryId">
          {{ isAdding?"添加中...":"新增商品" }}
        </button>
        <span class="tip-success" v-if="msg">{{ msg }}</span>
      </div>
    </div>

    <!-- 商品列表 -->
    <div class="card">
      <h3>商品列表</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>商品ID</th>
            <th>商品名</th>
            <th>商品价格</th>
            <th>商品状态</th>
            <th>操作栏</th>
            <th>上下架</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in products" :key="item.productId">
            <td>{{ item.productId }}</td>
            <td>{{ item.productName }}</td>
            <td v-if="editId===item.productId">
              <input class="table-input" type="number" step="0.01" v-model="editPrice">
            </td>
            <td v-else>{{ item.salePrice }}</td>
            <td>{{ item.onlineStatus===1?"上架":"下架" }}</td>
            <td>
              <button class="btn-edit" v-if="!(editId===item.productId)" @click="startEdit(item)">修改价格</button>
              <div v-else class="btn-group">
                <button class="btn-save" @click="confirmPrice(item)">保存</button>
                <button class="btn-cancel" @click="cancelEdit">取消</button>
              </div>
            </td>
            <td>
              <button class="btn-status" @click="changeOnlineStatus(item)">
                {{ item.onlineStatus === 1 ? "下架" : "上架" }}
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 物料库存 -->
    <div class="card">
      <h3>物料库存</h3>
      <div class="material-wrap" v-for="item in materialList" :key="item.matCategoryId">
        <h4 class="category-title">📦 {{ item.categoryName }}</h4>
        <table class="data-table">
          <thead>
            <tr>
              <th>物料ID</th>
              <th>物料名称</th>
              <th>单位</th>
              <th>安全阈值</th>
              <th>库存</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="item.materialList.length === 0">
              <td colspan="5" class="empty-row">该分类下暂无物料</td>
            </tr>
            <tr v-for="value in item.materialList" :key="value.materialId">
              <td>{{ value.materialId }}</td>
              <td>{{ value.materialName }}</td>
              <td>{{ value.unit }}</td>
              <td>{{ value.safeStock }}</td>
              <td>{{ value.currentStock }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <div class="nav-link">
      <router-link to="/about">进入搜索页面</router-link>
    </div>
  </div>
</template>

<style scoped>
.container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
  font-family: "Microsoft Yahei", sans-serif;
}
.card {
  background: #ffffff;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  padding: 24px;
  margin-bottom: 24px;
}
h3 {
  margin-top: 0;
  margin-bottom: 20px;
  color: #333;
  border-left: 4px solid #409eff;
  padding-left: 12px;
}
.category-title {
  background-color: #f5f7fa;
  padding: 8px 14px;
  border-radius: 6px;
  color: #222;
}
.form-row {
  margin-bottom: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
}
.form-row label {
  width: 90px;
  color: #555;
}
input, select {
  padding: 8px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 6px;
  outline: none;
  transition: border-color 0.2s;
}
input:focus, select:focus {
  border-color: #409eff;
}
.form-btn {
  display: flex;
  align-items: center;
  gap:16px;
}
.tip-success {
  color: #00b42a;
}

/* 表格样式 */
.data-table {
  width: 100%;
  border-collapse: collapse;
}
.data-table th,
.data-table td {
  border: 1px solid #ebeef5;
  padding: 12px;
  text-align: center;
  font-size: 14px;
}
.data-table th {
  background-color: #fafafa;
  color: #333;
}
.data-table tbody tr:hover {
  background-color: #f6faff;
}
.table-input {
  width: 90px;
}
.empty-row {
  color:#999;
}

/* 按钮通用 */
button {
  padding: 6px 12px;
  border-radius: 5px;
  border: none;
  cursor: pointer;
  transition: opacity 0.2s;
}
button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
.btn-primary {
  background-color: #409eff;
  color:#fff;
}
.btn-edit {
  background-color: #67c23a;
  color:#fff;
}
.btn-save {
  background-color: #409eff;
  color:#fff;
}
.btn-cancel {
  background-color: #909399;
  color:#fff;
}
.btn-status {
  background-color: #e6a23c;
  color:#fff;
}
.btn-group {
  display: flex;
  gap:6px;
  justify-content: center;
}

.nav-link {
  margin-top:10px;
}
.nav-link a {
  color:#409eff;
}
</style>