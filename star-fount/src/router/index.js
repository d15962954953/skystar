import {createRouter, createWebHashHistory} from "vue-router";

const router = createRouter({
    history: createWebHashHistory(),
    routes: [
        {
            path:'/' ,
            name:'welcome-login',
            component:()=>import('@/views/welcome/LoginPage.vue'),
        },
        {
            path:'/admin/index',
            name:'admin',
            component:()=>import('@/views/admin/index.vue'),
            children: [
                {
                    path: '1',
                    name: 'admin-index-1',
                    component:()=>import('@/views/admin/index.vue'),
                },
                {
                    path: '2',
                    name: 'admin-index-2',
                    component:()=>import('@/views/admin/index.vue'),
                },
                {
                    path: '3',
                    name: 'admin-index-3',
                    component:()=>import('@/views/admin/index.vue'),
                }
            ]
        }
    ]
})

export default router