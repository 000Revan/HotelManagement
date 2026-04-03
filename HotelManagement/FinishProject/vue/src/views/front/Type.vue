<template>
  <div class="all">

    <el-card id="section1" class="section_search">
      <div class="section-in">
        <div class="find_box" >
          <el-input class="icon_search_text" placeholder="请输入房型名称" size="medium" v-model="search.typeName" >
            <i slot="prefix" class="el-input__icon el-icon-search"></i>
          </el-input>
          <el-button class="icon_search" type="success" size="small"@click="load">查询</el-button>
        </div>
      </div>
    </el-card>

    <el-card id="section2" class="section">
      <div slot="header" class="section-in-title">
        <p>房型列表</p>
      </div>
      <div class="section-in">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(type, index) in tableData" :key="index">
            <el-card class="room-card" shadow="hover" @click.native="goToBooking(type.typeId)">
              <el-image :src="type.roomImage" fit="cover"></el-image>
              <div class="room-info">
                <h3>{{ type.typeName }}</h3>
                <p class="bedType">{{ type.bedType }}</p>
                <div class="price-container">
                  <span class="price-number">￥{{ type.price }}</span>
                  <span class="price-unit">/晚</span>
                </div>

              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>




      <!--分页-->
      <div class="block">
        <el-pagination
            background
            @current-change="handleCurrentChange"
            :current-page="pageNum"
            :page-size="8"
            layout="total, prev, pager, next"
            :total="total">
        </el-pagination>
      </div>

    </el-card>


  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  name: "Index",
  data() {
    return {
      input: '',
      pageNum: 1,
      total: 0,
      search: {},
      tableData: [],
    };
  },
  //实例创建完成后调用
  created() {
    this.load();
  },
  methods: {
    // 页码变化时的回调
    handleCurrentChange(pageNum) {
      this.pageNum = pageNum;
      this.load();
    },

    // 跳转到预定页面
    goToBooking(typeId) {
      this.$router.push(`/front/booking/${typeId}`);
    },

    /*调用接口获取房型数据*/
    load() {
      request.post("/roomtype/page?pageNum=" + this.pageNum, this.search).then(res => {
        if (res.code === '0') {
          this.tableData = res.data.list;
          this.total = res.data.total;
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

  },
};
</script>

<style scoped>
@import "@/assets/index.css";
</style>