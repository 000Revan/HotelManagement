import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {path: '/register', name: 'register', component: () => import(/* webpackChunkName: "about" */ '../views/Register.vue')},
  {path: '/login', name: 'login', component: () => import(/* webpackChunkName: "about" */ '../views/Login.vue')},


  /*后端路由*/
  {path: '/manager', name: 'manager', component: () => import(/* webpackChunkName: "about" */ '../views/ManagerLayout.vue'),
    children:[
    {path:'home',component:()=>import('../views/manager/HomeView.vue')},
    {path:'admin', component:()=>import('../views/manager/Admin.vue')},
    {path:'user', component:()=>import('../views/manager/User.vue')},
    {path:'room', component:()=>import('../views/manager/Room.vue')},
    {path:'roomtype', component:()=>import('../views/manager/RoomType.vue')},
    {path:'order', component:()=>import('../views/manager/Order.vue')},
    {path:'notices', component:()=>import('../views/manager/Notices.vue')},
    {path:'comment', component:()=>import('../views/manager/Comment.vue')},
  ]
  },
  /*前端路由*/
  {path: '/front', name: 'front', component: () => import(/* webpackChunkName: "about" */ '../views/FrontLayout.vue'),
    children:[
      {path:'index',component:()=>import('../views/front/Index.vue')},
      {path:'type',component:()=>import('../views/front/Type.vue')},
      {path:'myOrder',component:()=>import('../views/front/Myorder.vue')},
      {path:'personal',component:()=>import('../views/front/Personal.vue'),
        children:[
          {path:'overall',component:()=>import('../views/front/personal/overall.vue')},
          {path:'account',component:()=>import('../views/front/personal/account.vue')},
          {path:'safe',component:()=>import('../views/front/personal/safe.vue')},

        ]},
      {path:'booking/:typeId',component:()=>import('../views/front/Booking.vue'), props: true
      // 将路由参数作为props传递
      },
    ]
  },
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
  return originalPush.call(this, location).catch(err => err)
}

// 路由守卫
router.beforeEach((to ,from, next) => {
  if (to.path === '/') {
    return next("/login");
  }
  let user = localStorage.getItem("user");
  if (!user && to.path !== '/login' && to.path !== '/register' && to.path !== '/front/index') {
    return next("/login");
  }
  next();
})



export default router
