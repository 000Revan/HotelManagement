<template>
  <div>
    <el-container style="height: 500px;">

      <!--左侧导航栏-->
      <el-aside class="m-aside">
        <!--logo和系统名称-->
        <div class="m-sysName">
<!--          <img src="@/assets/logo.png" alt="" style="width: 10%">-->
          <span class="m-nameText">酒店管理系统</span>
        </div>

        <!--侧边菜单栏-->
        <el-menu class="el-menu" :default-active="$route.path" router>

          <el-menu-item index="/manager/home">
            <i class="el-icon-user"></i>系统首页
          </el-menu-item>

          <el-submenu index="2" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-user"></i>用户管理</template>
            <el-menu-item index="/manager/admin">管理员管理</el-menu-item>
            <el-menu-item index="/manager/user">普通用户管理</el-menu-item>
          </el-submenu>
          <el-submenu index="3" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-notebook-2"></i>客房管理</template>
            <el-menu-item index="/manager/room">客房信息</el-menu-item>
            <el-menu-item index="/manager/roomtype">房型信息</el-menu-item>
          </el-submenu>
          <el-submenu index="4" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-notebook-2"></i>订单管理</template>
            <el-menu-item index="/manager/order">订单信息</el-menu-item>
<!--            <el-menu-item index="2-2">选项2</el-menu-item>-->
          </el-submenu>

<!--          <el-submenu index="5" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-notebook-2"></i>酒店餐饮管理</template>
            <el-menu-item index="2-1">选项1</el-menu-item>
            <el-menu-item index="2-2">选项2</el-menu-item>
          </el-submenu>-->
          <el-submenu index="6" v-if="user.role === 1">
            <template slot="title"><i class="el-icon-notebook-2"></i>信息管理</template>
            <el-menu-item index="/manager/notices">公告信息</el-menu-item>
            <el-menu-item index="/manager/comment">评论信息</el-menu-item>
          </el-submenu>
<!--          <el-submenu index="7">
            <template slot="title"><i class="el-icon-s-operation"></i>系统设置</template>
            <el-menu-item index="">1</el-menu-item>
            <el-menu-item index="3-2">选项2</el-menu-item>
          </el-submenu>-->
        </el-menu>
      </el-aside>

      <!--右侧-->
      <el-container class="right-container">
        <!--顶部右侧-->

        <el-header class="top-header">
          <img class="head-portrait" :src="user.avatar" alt="">
          <span class="el-header">{{ user.userName }}</span>

          <el-dropdown>
            <i class="el-icon-setting"></i>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item>个人信息</el-dropdown-item>
              <div @click="logout()">
                <el-dropdown-item>退出登录</el-dropdown-item>
              </div>
            </el-dropdown-menu>
          </el-dropdown>


        </el-header>

        <!--主体右侧内容区-->
        <el-main>
          <div>
            <router-view/>
          </div>

        </el-main>

      </el-container>
    </el-container>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  name: "ManagerLayout",

  data() {
    return {
      // 定义User对象，从缓存里取值
      user: JSON.parse(localStorage.getItem("user") || {}),
    }
  },


  methods: {
    // 退出登录方法
    logout() {
      //主动清除缓存
      localStorage.removeItem("user");
      //路由跳转到登录界面
      this.$router.push("/login");
    }
  }

}
</script>

<style scoped>
@import "@/assets/manage.css";
@import "@/assets/content.css";
</style>





