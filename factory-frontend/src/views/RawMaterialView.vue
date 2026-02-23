<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const materials = ref([])
const form = ref({ name: '', stockQuantity: 0 })
const isEditing = ref(false)
const currentId = ref(null)

const fetchMaterials = async () => {
  const res = await axios.get('http://localhost:8080/api/raw-materials')
  materials.value = res.data
}

const save = async () => {
  if (isEditing.value) {
    await axios.put(`http://localhost:8080/api/raw-materials/${currentId.value}`, form.value)
  } else {
    await axios.post('http://localhost:8080/api/raw-materials', form.value)
  }
  resetForm()
  fetchMaterials()
}

const edit = (item) => {
  form.value = { ...item }; currentId.value = item.id; isEditing.value = true
}

const remove = async (id) => {
  await axios.delete(`http://localhost:8080/api/raw-materials/${id}`)
  fetchMaterials()
}

const resetForm = () => {
  form.value = { name: '', stockQuantity: 0 }; isEditing.value = false; currentId.value = null
}

onMounted(fetchMaterials)
</script>

<template>
  <div style="padding: 20px;">
    <h1>Manage Raw Materials</h1>
    <form @submit.prevent="save" style="margin-bottom: 20px;">
      <input v-model="form.name" placeholder="Name" required />
      <input v-model.number="form.stockQuantity" type="number" placeholder="Stock Quantity" required />
      <button type="submit">{{ isEditing ? 'Update' : 'Add' }}</button>
      <button v-if="isEditing" @click="resetForm" type="button">Cancel</button>
    </form>

    <table border="1" width="100%">
      <thead><tr><th>Name</th><th>Stock Quantity</th><th>Actions</th></tr></thead>
      <tbody>
        <tr v-for="m in materials" :key="m.id">
          <td>{{ m.name }}</td><td>{{ m.stockQuantity }}</td>
          <td>
            <button @click="edit(m)">Edit</button>
            <button @click="remove(m.id)">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>