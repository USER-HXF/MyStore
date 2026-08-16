<script setup>
import { ref } from 'vue'

const isSearch = ref(false)

const search = ref('')
const products = ref([])
const loading = ref(false)
const error = ref('')

const doSearch = async (productName)=>{
  try{
    isSearch.value = true
    loading.value = true
    error.value = ''
    const response = await fetch('/api/product/search',{
      method:'POST',
      headers: { 'Content-Type': 'application/json' },
      body:JSON.stringify({
        productName:productName
      })
    })
    if(!response.ok) throw new Error(`HTTP ${response.status}:${response.statusText}`)
    products.value = await response.json()
  }catch(err){
    error.value = err.message
  }finally{
    loading.value=false
  }
}
</script>
<template>
  <div>
    <input placeholder="输入要查询的商品名称" v-model="search">
    <button @click="doSearch(search)">Search</button>
  </div>
  <p v-if="loading">搜索中ing...</p>
  <p v-if="error">{{ error}}</p>
  <div>
    <table v-if="products.length > 0" >
      <thead>
        <tr>
          <th>商品id</th>
          <th>商品名称</th>
          <th>商品价格</th>
          <th>商品状态</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in products" :key="item.productId">
          <td>{{ item.productId }}</td>
          <td>{{ item.productName }}</td>
          <td>{{ item.salePrice }}</td>
          <td>{{ item.onlineStatus===1?"上架":"下架" }}</td>
        </tr>
      </tbody>
    </table>
    <div v-else-if="products.length===0 && isSearch">
      <p>查询不到你输入的商品</p>
    </div>
  </div>
</template>

<style>
</style>
