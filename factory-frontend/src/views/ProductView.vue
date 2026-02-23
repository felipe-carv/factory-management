<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const products = ref([])
const rawMaterials = ref([])
const form = ref({ name: '', price: 0, composition: [] })

const fetchAll = async () => {
  try {
    const [pRes, mRes] = await Promise.all([
      axios.get('http://localhost:8080/api/products'),
      axios.get('http://localhost:8080/api/raw-materials')
    ])
    products.value = pRes.data
    rawMaterials.value = mRes.data
  } catch (err) { console.error(err) }
}

const addCompositionItem = () => {
  form.value.composition.push({ rawMaterial: { id: null }, quantity: 0 })
}

const save = async () => {
  await axios.post('http://localhost:8080/api/products', form.value)
  form.value = { name: '', price: 0, composition: [] }
  fetchAll()
}

const removeProduct = async (id) => {
  await axios.delete(`http://localhost:8080/api/products/${id}`)
  fetchAll()
}

onMounted(fetchAll)
</script>

<template>
  <div style="padding: 20px;">
    <h1>Manage Products</h1>
    <form @submit.prevent="save" style="border: 1px solid #ccc; padding: 15px; margin-bottom: 20px;">
      <input v-model="form.name" placeholder="Product Name" required /><br><br>
      <input v-model.number="form.price" type="number" placeholder="Price" required /><br><br>
      <h3>Composition</h3>
      <div v-for="(item, index) in form.composition" :key="index" style="margin-bottom: 5px;">
        <select v-model="item.rawMaterial.id" required>
          <option v-for="m in rawMaterials" :key="m.id" :value="m.id">{{ m.name }}</option>
        </select>
        <input v-model.number="item.quantity" type="number" placeholder="Qtd" style="width: 50px;" required />
      </div>
      <button type="button" @click="addCompositionItem">+ Add Raw Material</button><br><br>
      <button type="submit">Register Product</button>
    </form>

    <table border="1" width="100%">
      <thead><tr><th>Name</th><th>Price</th><th>Actions</th></tr></thead>
      <tbody>
        <tr v-for="p in products" :key="p.id">
          <td>{{ p.name }}</td><td>R$ {{ p.price }}</td>
          <td><button @click="removeProduct(p.id)">Delete</button></td>
        </tr>
      </tbody>
    </table>
  </div>
</template>