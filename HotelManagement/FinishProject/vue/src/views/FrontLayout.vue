<template>
  <div id="FrontLayout">
    <!-- Header 部分 -->
    <el-header class="header">
      <!-- 左侧部分 -->
      <div class="header-left">
        <h1>酒店管理系统</h1>
      </div>

      <!-- 中间部分 -->
      <div class="header-center">
        <el-menu
            :default-active="activeIndex"
            router
            class="el-menu-demo"
            mode="horizontal"
            text-color="black"
            active-text-color="#409EFF">
          <!-- 首页 Submenu 仅在当前页面是主页时展开 -->

          <el-menu-item index="/front/index" v-if="$route.path !== '/front/index'">首页</el-menu-item>
          <el-submenu index="/front/index" v-if="$route.path === '/front/index'" class="custom-submenu">
            <template slot="title">首页</template>
            <el-menu-item class="custom-menu-item" ><div class="menu-item-content" @click="scrollTo('section1')">首页</div>></el-menu-item>
            <el-menu-item class="custom-menu-item"><div class="menu-item-content" @click="scrollTo('section2')">热门房型推荐</div>></el-menu-item>
<!--            <el-menu-item class="custom-menu-item"><div class="menu-item-content" @click="scrollTo('section3')">导航三</div></el-menu-item>-->
            <el-menu-item class="custom-menu-item"><div class="menu-item-content" @click="scrollTo('section4')">酒店公告</div></el-menu-item>
          </el-submenu>

          <!-- 其他菜单项 -->
          <el-menu-item index="/front/type">房型列表</el-menu-item>
          <el-menu-item index="/front/myOrder">我的预定</el-menu-item>
          <el-menu-item index="4"></el-menu-item>
          <el-menu-item index="5"></el-menu-item>
        </el-menu>
      </div>

      <!-- 右侧部分  -->
      <div class="header-right">
        <div class="user-info">
          <el-dropdown trigger="hover">
            <el-avatar :size="40" :src="user.avatar" class="avatar"></el-avatar>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item @click.native="personal()">个人中心</el-dropdown-item>
              <el-dropdown-item @click.native="logout()">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </div>
    </el-header>

    <!-- Main 内容区域 -->
    <el-main class="main">
      <router-view/>
    </el-main>

    <!-- Footer 部分 -->
    <el-footer class="footer">
      <p>© 2025 酒店管理系统 版权所有</p>
    </el-footer>
  </div>
</template>

<script>
export default {
  name: "App",
  data() {
    return {
      activeIndex: '/front/index',
      user: JSON.parse(localStorage.getItem("user") || '{}'),
    };
  },
  methods: {
    logout() {
      localStorage.removeItem("user");
      this.$router.push("/login");
    },
    personal() {
      this.$router.push("/front/personal/overall");
    },
    scrollTo(id) {
      const element = document.getElementById(id);
      if (element) {
        element.scrollIntoView({/*使用 scrollIntoView 方法实现平滑滚动*/
          behavior: 'smooth'/*实现平滑效果*/
        });
      }
    }
  }
};
</script>

<style scoped>
@import '@/assets/front.css';
</style>