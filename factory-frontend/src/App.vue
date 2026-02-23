<template>
  <nav style="padding: 20px; background: #eee; margin-bottom: 20px;">
    <RouterLink to="/" style="margin-right: 10px;">Optimization</RouterLink> |
    <RouterLink to="/materials" style="margin-right: 10px; margin-left: 10px;">Raw Materials</RouterLink> |
    <RouterLink to="/products" style="margin-left: 10px;">Products</RouterLink>
  </nav>
  <RouterView />
</template>

<style>
body { font-family: sans-serif; margin: 0; }
nav a { text-decoration: none; color: #333; font-weight: bold; }
nav a.router-link-exact-active { color: #42b983; }
</style>