<template>
  <div class="all">
    <div class="personal-box">
      <!-- 左侧菜单区域 -->
      <el-aside width="30%">
        <el-menu
            class="menu"
            :default-active="$route.path"
            router
            active-text-color="#409EFF"
            text-color="#333"
            background-color="#f8f9fa"
        >
          <!-- 个人中心 -->
          <el-submenu index="1" class="custom-submenu">
            <template #title>
              <span class="menu-title">
                <i class="el-icon-user"></i>
                个人中心
              </span>
            </template>
            <el-menu-item index="/front/personal/overall" class="menu-item">
              <i class="el-icon-document"></i>
              <span>我的信息</span>
            </el-menu-item>
            <el-menu-item index="/front/personal/safe" class="menu-item">
              <i class="el-icon-lock"></i>
              <span>账号安全</span>
            </el-menu-item>
          </el-submenu>
        </el-menu>
      </el-aside>

      <el-main class="content">
        <router-view/>
      </el-main>
    </div>
  </div>
</template>

<script>
export default {
  name: "Personal",
  data() {
    return {};
  },
  methods: {},
};
</script>

<style scoped>
@import "@/assets/personal.css";

.all {
  display: flex;
  flex-direction: column;
  place-items: center;
  min-height: 100vh;
  padding: 20px 0;
}

.personal-box {
  display: flex;
  width: 80%;
  max-width: 1200px;
  min-height: 600px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.menu {
  border-right: none;
  height: 100%;
  padding: 20px 0;
}

.custom-submenu {
  margin: 10px 0;
}

.menu-title {
  font-size: 16px;
  font-weight: 500;
}

.menu-item {
  margin: 5px 0;
  transition: all 0.3s;
}

.menu-item:hover {
  background-color: #ecf5ff !important;
}

.menu-item i {
  margin-right: 10px;
  color: #409EFF;
}

.content {
  padding: 30px;
  background-color: #fff;
  border-left: 1px solid #ebeef5;
}

.el-aside {
  background-color: #f8f9fa;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .personal-box {
    flex-direction: column;
    width: 95%;
  }

  .el-aside {
    width: 100% !important;
  }
}
</style>