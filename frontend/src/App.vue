<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
import HelloWorld from './components/HelloWorld.vue'
</script>

<template>

    <!-- 导航栏 -->
    <header>
        <div class="container">
            <nav>
                <div class="logo">
                    <i class="fas fa-store"></i>
                    <span>优选购</span>
                </div>
                <ul class="nav-links">
                    <li><a href="#">首页</a></li>
                    <li><a href="#">商品</a></li>
                    <li><a href="#">促销</a></li>
                    <li><a href="#">关于我们</a></li>
                    <li>
                        <a href="#" class="cart-icon" @click="showCart = true">
                            <i class="fas fa-shopping-cart"></i>
                            <span class="cart-count" v-if="cartItems.length > 0">{{ cartItemCount }}</span>
                        </a>
                    </li>
                    <li>欢迎，{{username}}</li>
                    <li><a href="/logout">登出</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <!-- 主内容区 -->
    <div class="container">
        <div class="main-content">
            <!-- 侧边栏 -->
            <div class="sidebar">
                <h3>商品分类</h3>
                <ul class="category-list">
                    <li v-for="category in categories" :key="category.id">
                        <a href="#" @click.prevent="selectCategory(category)">{{ category.name }}</a>
                    </li>
                </ul>
            </div>




            <!-- 商品列表 -->
            <div class="products">
                <div class="products-header">
                    <h2>热门商品</h2>
                    <div>
                        <input type="text" placeholder="搜索商品..." v-model="searchQuery" class="btn-outline"
                            style="padding: 8px;">
                    </div>
                </div>
                <div class="products-grid">
                    <div class="product-card" v-for="product in filteredProducts" :key="product.id">
                        <div class="product-image">
                            <img :src="product.image" :alt="product.name">
                        </div>
                        <div class="product-info">
                            <div class="product-title">{{ product.name }}</div>
                            <div class="product-price">¥{{ product.price.toFixed(2) }}</div>
                            <div class="product-actions">
                                <button class="btn btn-outline" @click="viewProduct(product)">查看详情</button>
                                <button class="btn btn-primary" @click="addToCart(product)">加入购物车</button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- 购物车 -->
    <div class="overlay" :class="{ open: showCart }" @click="showCart = false"></div>
    <div class="cart-modal" :class="{ open: showCart }">
        <div class="cart-header">
            <h3>购物车</h3>
            <button @click="showCart = false">&times;</button>
        </div>
        <div class="cart-items">
            <div class="cart-item" v-for="item in cartItems" :key="item.product.id">
                <div class="cart-item-image">
                    <img :src="item.product.image" :alt="item.product.name" style="max-width: 100%; max-height: 100%;">
                </div>
                <div class="cart-item-info">
                    <div class="cart-item-title">{{ item.product.name }}</div>
                    <div class="cart-item-price">¥{{ (item.product.price * item.quantity).toFixed(2) }}</div>
                    <div class="cart-item-actions">
                        <button class="quantity-btn" @click="updateQuantity(item, item.quantity - 1)">-</button>
                        <input type="number" class="quantity-input" v-model.number="item.quantity" min="1"
                            @change="updateQuantity(item, item.quantity)">
                        <button class="quantity-btn" @click="updateQuantity(item, item.quantity + 1)">+</button>
                        <button class="remove-btn" @click="removeFromCart(item)">
                            <i class="fas fa-trash"></i>
                        </button>
                    </div>
                </div>
            </div>
            <div v-if="cartItems.length === 0" style="text-align: center; padding: 20px;">
                购物车为空
            </div>
        </div>
        <div class="cart-footer">
            <div class="cart-total">
                <span>总计:</span>
                <span>¥{{ cartTotal.toFixed(2) }}</span>
            </div>
            <button class="checkout-btn" :disabled="cartItems.length === 0" @click="postCartItems()">结算</button>
        </div>
    </div>

    <!--header>
    <img alt="Vue logo" class="logo" src="@/assets/logo.svg" width="125" height="125" />

    <div class="wrapper">
      <HelloWorld msg="You did it!" />

      <nav>
        <RouterLink to="/">Home</RouterLink>
        <RouterLink to="/about">About</RouterLink>
      </nav>
    </div>
  </header>

  <RouterView /-->
</template>
<script lang="ts">
export default {
    name: 'App',
    data() {
        return {
            showCart: false,
            searchQuery: '',
            selectedCategory: null,
            categories: [],
            products: [],
            cartItems: [],
            username: '',
        }
    },
    computed: {
        filteredProducts() {
            let filtered = this.products;

            if (this.selectedCategory) {
                // alert("selectedCategory");
                // alert(this.selectedCategory.id);
                filtered = filtered.filter(product => product.categoryId === this.selectedCategory.id);

            }

            if (this.searchQuery) {
                const query = this.searchQuery.toLowerCase();
                filtered = filtered.filter(product =>
                    product.name.toLowerCase().includes(query)
                );
            }

            return filtered;
        },
        cartItemCount() {
            return this.cartItems.reduce((total, item) => total + item.quantity, 0);
        },
        cartTotal() {
            return this.cartItems.reduce((total, item) => total + (item.product.price * item.quantity), 0);
        }
    },
    mounted() {
        // 从 /api/products 用fetch加载数据
        fetch('/api/products')
            .then(response => response.json())
            .then(json => {
                this.products = json;
            });
        // 从 /api/categories 用fetch加载数据
        fetch('/api/categories')
            .then(response => response.json())
            .then(json => {
                this.categories = json;
            });

        // 向 /api/order 以post方式提交，cartItems对象
        
        fetch('/api/user')
            .then(response => response.json())
            .then(json => {
                this.username = json.username;
            });

    },
    methods: {
        postCartItems() {
            let order = {
                totalAmount: this.cartTotal,
                items: this.cartItems.map(item => {return {productId: item.product.id, quantity: item.quantity, price: item.product.price}})
            };
            fetch('/api/orders', {
                method: 'POST',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(order)
            })
                .then(response => response.json())
                .then(json => {
                    alert('提交成功');
                })
        },
        selectCategory(category: any) {
            this.selectedCategory = this.selectedCategory === category ? null : category;
        },
        viewProduct(product) {
            alert(`查看商品: ${product.name}\n价格: ¥${product.price.toFixed(2)}`);
        },
        addToCart(product) {
            const existingItem = this.cartItems.find(item => item.product.id === product.id);

            if (existingItem) {
                existingItem.quantity++;
            } else {
                this.cartItems.push({
                    product: product,
                    quantity: 1
                });
            }

            this.showCart = true;
        },
        updateQuantity(item, newQuantity) {
            if (newQuantity < 1) {
                newQuantity = 1;
            }

            item.quantity = newQuantity;
        },
        removeFromCart(item) {
            const index = this.cartItems.indexOf(item);
            if (index !== -1) {
                this.cartItems.splice(index, 1);
            }
        }
    }

}
</script>

<style scoped>
/** 
header {
  line-height: 1.5;
  max-height: 100vh;
}

.logo {
  display: block;
  margin: 0 auto 2rem;
}

nav {
  width: 100%;
  font-size: 12px;
  text-align: center;
  margin-top: 2rem;
}

nav a.router-link-exact-active {
  color: var(--color-text);
}

nav a.router-link-exact-active:hover {
  background-color: transparent;
}

nav a {
  display: inline-block;
  padding: 0 1rem;
  border-left: 1px solid var(--color-border);
}

nav a:first-of-type {
  border: 0;
}

@media (min-width: 1024px) {
  header {
    display: flex;
    place-items: center;
    padding-right: calc(var(--section-gap) / 2);
  }

  .logo {
    margin: 0 2rem 0 0;
  }

  header .wrapper {
    display: flex;
    place-items: flex-start;
    flex-wrap: wrap;
  }

  nav {
    text-align: left;
    margin-left: -1rem;
    font-size: 1rem;

    padding: 1rem 0;
    margin-top: 1rem;
  }
}*/
</style>
