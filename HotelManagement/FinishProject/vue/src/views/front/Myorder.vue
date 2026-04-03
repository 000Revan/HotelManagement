<template>
  <div class="all">

    <el-card id="section1" class="section_search">
      <div class="section-in">
        <div class="content_find_add">
          <div class="content_find_box">
            <el-select
                v-model="search.typeId"
                filterable
                placeholder="请选择房间类型"
                size="small"
                style="width: 200px; margin-right: 10px"
            >
              <el-option
                  v-for="item in typeOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
              </el-option>
            </el-select>
            <el-button class="icon_search" type="success" size="small" @click="load">查询</el-button>
          </div>

        </div>
      </div>
    </el-card>

    <el-card id="section2" class="section">
      <div slot="header" class="section-in-title">
        <p>我的订单</p>
      </div>
      <div class="section-in">
        <!--信息显示-->
        <!--data绑定'tableData'-->
        <el-table class="content_table" :data="tableData" border :fit="true" stripe
                  :cell-style="{ textAlign:'center'}" :header-cell-style="{ textAlign:'center'}">
          <!--展示prop="tableData中的属性值"-->


          <el-table-column prop="orderType" label="预定房型"></el-table-column>
          <el-table-column prop="orderRoom" label="房间号"></el-table-column>
          <el-table-column prop="dayStart" label="入住时间"></el-table-column>
          <el-table-column prop="dayEnd" label="退房时间"></el-table-column>
          <el-table-column prop="settlement" label="总计金额/元"></el-table-column>
          <el-table-column prop="time" label="创建时间"></el-table-column>
          <el-table-column prop="textarea" label="备注"></el-table-column>

          <el-table-column fixed="right" label="操作">
            <template slot-scope="scope">

              <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.orderId)" style="margin-left: 10px">
                <el-button size="small" type="text" slot="reference">退订</el-button>
              </el-popconfirm>
            </template>
          </el-table-column>

        </el-table>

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
      </div>



    </el-card>


  </div>
</template>

<script>
import request from "@/utils/request";
import {getUserId} from "@/services/auth";

export default {
  name: "Index",
  data() {
    return {
      userId:{},
      input: '',
      pageNum: 1,
      total: 0,
      search: {
        typeId:''
      },
      tableData: [],
      typeOptions: [
        { value: '0', label: '全部房型' },
        { value: '1', label: '优选大床房（无窗）' },
        { value: '2', label: '智选大床房（有窗）' },
        { value: '3', label: '智享大床房（有窗）' },
        { value: '4', label: '智享双床房（有窗）' },
        { value: '5', label: '智享亲子房（有窗）' },
        { value: '6', label: '智享三人房（有窗）' }
      ],
    };
  },
  //实例创建完成后调用
  created() {
    this.search.typeId='0';
    this.load();
  },
  methods: {
    // 页码变化时的回调
    handleCurrentChange(pageNum) {
      this.pageNum = pageNum;
      this.load();
    },

    // 根据ID删除某条数据
    del(orderId) {
      // 先获取要删除的订单信息，获取订单关联的房间号
      const order = this.tableData.find(item => item.orderId === orderId);
      /*console.log("返回数据:", order.roomId);*/
      if (!order) {
        this.$notify.error('未找到订单信息');
        return;
      }

      request.delete("/orders/" + orderId).then(res => {
        if (res.code === '0') {
          this.$notify.success('退订成功');
          this.load();
          return request.post(`/room/updateStatus/${order.roomId}/空闲`);
        } else {
          this.$notify.error(res.msg);
        }
      });
    },


    /*调用接口获取房型数据*/

    load() {
      this.userId = getUserId();
      const numUserId = parseInt(this.userId);
      /*console.log("userId:",numUserId);
      console.log("search:",this.search);*/
      request.post("/orders/pageByUser",{
        search:this.search,
        userId:numUserId,
          pageNum:this.pageNum,
      } ).then(res => {
      if (res.code === '0') {
          /*console.log("API 返回数据:", res);*/
          this.tableData = res.data.list;
          this.total = res.data.total;
        } else {
          this.$notify.error(res.msg);
        }
      }).catch(err => {
        console.error("请求失败:", err);
      });
    },

  },
};
</script>

<style scoped>
@import "@/assets/index.css";
</style>