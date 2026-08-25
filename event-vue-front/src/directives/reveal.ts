import type { Directive, DirectiveBinding } from 'vue'

type Animation = 'up' | 'down' | 'left' | 'right' | 'scale' | 'fade'

interface RevealValue {
  delay?: number
  animation?: Animation
}

const observerMap = new WeakMap<HTMLElement, IntersectionObserver>()

export const vReveal: Directive<HTMLElement, RevealValue | undefined> = {
  mounted(el, binding: DirectiveBinding<RevealValue | undefined>) {
    const value = binding.value || {}
    const animation = value.animation || 'up'
    const delay = value.delay || 0

    el.style.transitionDelay = delay + 'ms'
    el.classList.add('reveal-' + animation)

    const activate = () => {
      el.classList.add('active')
    }

    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            activate()
            observer.unobserve(entry.target)
          }
        })
      },
      { threshold: 0.08, rootMargin: '0px 0px -40px 0px' }
    )

    observer.observe(el)
    observerMap.set(el, observer)

    if (el.getBoundingClientRect().top < window.innerHeight) {
      activate()
      observer.unobserve(el)
    }
  },

  unmounted(el) {
    const observer = observerMap.get(el)
    if (observer) {
      observer.disconnect()
      observerMap.delete(el)
    }
  },
}
