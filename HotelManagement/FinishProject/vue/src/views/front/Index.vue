<template>
  <div class="all">

    <el-card id="section1" class="section">
      <div slot="header" class="section-in-title">
        <p>首页</p>
      </div>
      <div class="section-in">
        <el-image :src="require('../../assets/roomType/1.jpg')" fit="fill" style="width: 100%"></el-image>
      </div>
    </el-card>

    <el-card id="section2" class="section">
      <div slot="header" class="section-in-title">
        <p>热门房型推荐</p>
      </div>
      <div class="section-in">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="8" v-for="(room, index) in rooms" :key="index">
            <el-card class="room-card" shadow="hover">
              <el-image :src="room.image" fit="cover"></el-image>
              <div class="room-info">
                <h3>{{ room.name }}</h3>
                <p class="price">{{ room.price }}</p>
                <p class="spec">{{ room.spec }}</p>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </el-card>



    <el-card id="section4" class="section">
      <div slot="header" class="section-in-title">
        <p>公告</p>
      </div>
      <div class="section-in">
        <div v-for="(notice, index) in tableData" :key="index" class="notice-item">
          <div class="notice-title">{{ notice.title }}</div>
          <div class="notice-content" v-html="notice.content"></div>
          <div class="notice-time">{{ notice.time }}</div>
        </div>
      </div>
    </el-card>




  </div>
</template>

<script>
import request from "@/utils/request";
import E from "wangeditor";

export default {
  name: "Index",
  data() {
    return {
      input: '',
      pageNum: 1,
      total:0,
      search:{},
      tableData: [],
      rooms: [
        {name: "智选大床房", price: "￥130", spec: "1张1.8米大床 | 有窗", image:require("../../assets/roomType/2.jpg")},
        {name: "智享双床房", price: "￥150", spec: "2张1.3米单人床 | 有窗",image:require("../../assets/roomType/4.jpg")},
        {name: "智享亲子房", price: "￥190", spec: "1张1.3米单人床及1张1.8米大床 | 有窗",image:require("../../assets/roomType/5.jpg")}
      ]
    };
  },
  //实例创建完成后调用
  created() {
    this.load();
  },
  //方法
  methods: {

    /*调用接口获取数据*/
    load() {
      request.post("/notices/page?pageNum=" + this.pageNum, this.search).then(res => {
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