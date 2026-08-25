<script setup lang="ts">
import { onMounted } from 'vue'
import { useRoute } from 'vue-router'
import HeroSection from '../components/landing/HeroSection.vue'
import HowItWorks from '../components/landing/HowItWorks.vue'
import AppServices from '../components/landing/AppServices.vue'
import AboutSection from '../components/landing/AboutSection.vue'
import WhyTitan from '../components/landing/WhyTitan.vue'
import StatsBanner from '../components/landing/StatsBanner.vue'
import YourQuestions from '../components/landing/YourQuestions.vue'
import CustumersTestimonial from '../components/landing/CustumersTestimonial.vue'
import DownloadApplications from '../components/landing/DownloadApplications.vue'
import TheFooter from '../components/landing/TheFooter.vue'

const route = useRoute()

onMounted(() => {
  if (route.hash) {
    const el = document.getElementById(route.hash.slice(1))
    if (el) {
      setTimeout(() => el.scrollIntoView({ behavior: 'smooth' }), 200)
    }
  }
})
</script>

<template>
  <main class="pt-6 lg:pt-8">
    <div id="accueil" class="scroll-mt-24"><HeroSection class="mx-2 md:mx-4 my-10" /><HowItWorks class="" /></div>
    <AppServices id="services" class="scroll-mt-24" /><AboutSection class="" />
    <div id="avantages" class="scroll-mt-24"><WhyTitan class="" /></div>
    <div id="statistiques" class="scroll-mt-24"><StatsBanner class="mt-10" /></div>
    <div id="faq" class="scroll-mt-24"><YourQuestions class="mt-10" /></div>
    <div id="temoignages" class="scroll-mt-24"><CustumersTestimonial class="mx-2 md:mx-4 my-10" /></div>
    <div id="telechargement" class="scroll-mt-24"><DownloadApplications class="mx-2 md:mx-4 my-10" /></div>
    <TheFooter id="contact" class="" />
  </main>
</template>
