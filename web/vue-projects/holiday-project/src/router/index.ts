import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'AllDestinations',
      component: () => import('../views/AllDestinationsView.vue'),
    },
    {
      path: '/about',
      name: 'about',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('../views/AboutView.vue'),
    },
    {
      path: '/home', // ancien chemin
      redirect: { name: 'AllDestinations' },
    },
    {
      path : '/hawaii',
      name : 'hawaii',
      component : ()=> import('../views/HawaiiVue.vue')
    },
    {
       path : '/preference',
      name : 'preference',
      component : () => import ("../views/PreferencesView.vue"),
    },
    {
      path: '/destination/:id',
      name: 'destination',
      component: () => import('../views/DestinationView.vue'),
      children: [
        {
          path : '',
          name: 'dest',
          redirect  : { name: 'description' },
        },
        {
          path : 'description',
          component : () => import('../views/destination/DescriptionsView.vue'),
          name : 'DestinationDescription',
        },
        {
          path : 'experience',
          component : () => import('../views/destination/ExperienceView.vue'),
          name : 'ExperienceDestination',
        },
      ]
    },
    {
      //  a mettre forcément a la fin
      path : "/:pathMatch(.*)*",
      name : "NotFound",
      component : () => import('../views/ErrorPage.vue'),
    }
  ],
})

export default router
