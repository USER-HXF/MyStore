<script setup>
import { useRouter, useRoute } from 'vue-router'
import { computed, ref } from 'vue'

const router = useRouter()
const route = useRoute()
const isOne = computed(() => route.path === '/')
const giveMsg = ()=>{
  if(username.value === "玩机器" && password.value==="6657"){
    sessionStorage.setItem('isLogin','true')
    router.push('/home')
  }else{
    username.value=''
    password.value=''
    tips.value = "账号密码错误"
    return 
  }
}

const tips = ref('')
const username = ref('')
const password = ref('')

</script>

<template>
  <header>
    <nav v-if="isOne">
      <input type="text" placeholder="请输入账号" v-model="username">
      <input type="text" placeholder="请输入密码" v-model="password">
      <button @click="giveMsg">登录</button>
      <p v-if="tips">{{ tips }}</p>
    </nav>
  </header>
  <main>
    <router-view></router-view>
  </main>
</template>

<style scoped>
</style>
