import { createRouter, createWebHistory } from 'vue-router'
import ProductionView from '../views/ProductionView.vue'
import RawMaterialView from '../views/RawMaterialView.vue'
import ProductView from '../views/ProductView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', component: ProductionView },
    { path: '/materials', component: RawMaterialView },
    { path: '/products', component: ProductView }
  ]
})

export default router