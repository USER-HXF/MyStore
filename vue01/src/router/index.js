import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
    },
    {
      path: '/home',
      name: 'home',
      component: HomeView,
      meta: { isClick: true }
    },
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/AboutView.vue'),
      meta: { isClick: true }
    },
  ],
})
router.beforeEach((to,from,next)=>{
  const isLogin = sessionStorage.getItem('isLogin')
  if(to.meta.isClick && !isLogin)
    next('/')
  else if(to.path==='/' && isLogin)
    next('/home')
  else
    next()    
})
export default router
