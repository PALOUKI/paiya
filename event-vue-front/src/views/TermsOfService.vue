<template>
  <div class="min-h-screen bg-white pt-32 pb-20">
    <div class="max-w-4xl mx-auto px-8 md:px-12">
      <div class="text-center mb-16">
        <div
          class="inline-block px-4 py-1.5 rounded-full bg-primary/5 text-primary text-[10px] font-black uppercase tracking-[0.3em] mb-6 border border-primary/10"
        >
          Légal
        </div>
        <h1 class="text-3xl md:text-4xl font-extrabold text-on-primary leading-[1.1] tracking-tight italic">
          Conditions Générales <br />
          <span class="text-primary">d'Utilisation</span>
        </h1>
        <p class="mt-4 text-on-primary/40 text-sm font-medium">Dernière mise à jour : juillet 2026</p>
      </div>

      <div class="space-y-10">
        <div v-for="(section, i) in sections" :key="i" class="prose max-w-none">
          <h2
            class="text-xl font-extrabold text-on-primary mb-4 tracking-tight uppercase flex items-center gap-3"
          >
            <span
              class="w-8 h-[2px] bg-primary inline-block"
            ></span>
            {{ section.title }}
          </h2>
          <div v-for="(paragraph, j) in section.content" :key="j">
            <p v-if="typeof paragraph === 'string'" class="text-on-primary/60 leading-relaxed mb-3 font-medium text-sm">
              {{ paragraph }}
            </p>
            <ul v-else class="list-disc pl-6 space-y-2 mb-4">
              <li
                v-for="(item, k) in paragraph"
                :key="k"
                class="text-on-primary/60 leading-relaxed font-medium text-sm"
              >
                {{ item }}
              </li>
            </ul>
          </div>
        </div>
      </div>

      <div class="mt-16 pt-12 border-t border-gray-100 text-center">
        <p class="text-on-primary/30 text-xs font-bold uppercase tracking-widest">
          © {{ new Date().getFullYear() }} Titan Event. Tous droits réservés.
        </p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
const sections = [
  {
    title: '1. Acceptation des Conditions',
    content: [
      "En accédant ou en utilisant la plateforme Titan Event (« la Plateforme »), vous reconnaissez avoir lu, compris et accepté d'être lié par les présentes Conditions Générales d'Utilisation (« CGU »). Si vous n'acceptez pas ces CGU, veuillez ne pas utiliser la Plateforme.",
      'Titan Event se réserve le droit de modifier ces CGU à tout moment. Les modifications prennent effet dès leur publication sur la Plateforme. Il est de votre responsabilité de consulter régulièrement les CGU.',
    ],
  },
  {
    title: '2. Définitions',
    content: [
      [
        '« Plateforme » : le site web et l\'application mobile Titan Event.',
        '« Organisateur » : toute personne physique ou morale créant et publiant un événement sur la Plateforme.',
        '« Participant » : toute personne utilisant la Plateforme pour consulter ou acheter des billets d\'événements.',
        '« Utilisateur » : toute personne accédant à la Plateforme, qu\'elle soit Organisateur ou Participant.',
        '« Contenu » : toutes les informations, textes, images, vidéos et autres matériels publiés sur la Plateforme.',
      ],
    ],
  },
  {
    title: '3. Inscription et Compte',
    content: [
      "Pour accéder à certains services, vous devez créer un compte. Vous êtes responsable de la confidentialité de vos identifiants et de toutes les activités effectuées sous votre compte.",
      "Vous vous engagez à fournir des informations exactes, complètes et à jour lors de l'inscription. Tout compte créé avec des informations frauduleuses peut être suspendu ou supprimé sans préavis.",
      'Titan Event se réserve le droit de refuser l\'inscription ou de supprimer tout compte en cas de violation des présentes CGU.',
    ],
  },
  {
    title: '4. Utilisation de la Plateforme',
    content: [
      "L'Utilisateur s'engage à utiliser la Plateforme conformément aux lois applicables et aux présentes CGU. Il est notamment interdit de :",
      [
        'Utiliser la Plateforme à des fins frauduleuses ou illicites.',
        'Perturber l\'intégrité ou la sécurité de la Plateforme.',
        'Tenter d\'accéder sans autorisation aux systèmes ou données de Titan Event.',
        'Publier du contenu diffamatoire, obscène ou violant les droits de tiers.',
        'Utiliser des robots ou scripts automatisés sans autorisation explicite.',
      ],
      "Tout manquement à ces obligations peut entraîner la suspension immédiate du compte et des poursuites judiciaires.",
    ],
  },
  {
    title: '5. Billetterie et Paiements',
    content: [
      "Titan Event facilite la vente de billets entre Organisateurs et Participants. Titan Event agit en tant qu'intermédiaire technique et n'est pas responsable des litiges entre Organisateurs et Participants concernant l'événement lui-même.",
      "Les prix des billets sont fixés par l'Organisateur. Les frais de service éventuels sont clairement indiqués avant la confirmation de l'achat.",
      "Les remboursements sont soumis à la politique de l'Organisateur. Titan Event peut faciliter les remboursements mais n'en est pas tenu responsable.",
      "Les billets achetés sont personnels et non transférables sauf indication contraire de l'Organisateur.",
    ],
  },
  {
    title: '6. QR Code et Accès aux Événements',
    content: [
      "Chaque billet est associé à un QR code unique et dynamique. Ce QR code constitue la preuve d'achat et doit être présenté pour accéder à l'événement.",
      "La reproduction, la modification ou le partage du QR code est strictement interdite. Titan Event n'est pas responsable de l'utilisation frauduleuse d'un QR code par un tiers.",
      "L'Organisateur est responsable de la vérification des QR codes à l'entrée de l'événement.",
    ],
  },
  {
    title: "7. Votes et Interactions",
    content: [
      "La Plateforme peut proposer des fonctionnalités de vote en direct pour certains événements. Chaque Participant dispose d'un nombre limité de votes définis par l'Organisateur.",
      "Les votes sont anonymes et leur résultat est publié en temps réel. Toute tentative de manipulation des votes entraînera l'annulation des votes concernés.",
    ],
  },
  {
    title: '8. Propriété Intellectuelle',
    content: [
      "Tous les droits de propriété intellectuelle relatifs à la Plateforme (marques, logos, design, code source) sont la propriété exclusive de Titan Event ou de ses concédants de licence.",
      "L'Utilisateur conserve ses droits sur le Contenu qu'il publie. En publiant du Contenu, il accorde à Titan Event une licence non exclusive, gratuite et mondiale pour utiliser, reproduire et afficher ce Contenu dans le cadre du fonctionnement de la Plateforme.",
    ],
  },
  {
    title: '9. Protection des Données',
    content: [
      "Titan Event collecte et traite vos données personnelles conformément à sa Politique de Confidentialité. En utilisant la Plateforme, vous consentez à cette collecte et à ce traitement.",
      "Vous disposez d'un droit d'accès, de rectification et de suppression de vos données. Pour exercer ces droits, contactez-nous via notre page Contact.",
    ],
  },
  {
    title: '10. Limitation de Responsabilité',
    content: [
      "Titan Event s'efforce d'assurer la disponibilité et la fiabilité de la Plateforme, mais ne peut garantir un fonctionnement ininterrompu ou sans erreur.",
      "Dans toute la mesure permise par la loi, Titan Event ne saurait être tenu responsable des dommages indirects, consécutifs ou imprévus résultant de l'utilisation ou de l'impossibilité d'utiliser la Plateforme.",
      'Titan Event n\'est pas responsable du contenu publié par les Organisateurs ou des événements qu\'ils organisent.',
    ],
  },
  {
    title: '11. Résiliation',
    content: [
      "L'Utilisateur peut supprimer son compte à tout moment depuis son profil. Titan Event peut suspendre ou résilier un compte en cas de violation des présentes CGU.",
      "La résiliation du compte n'affecte pas les droits et obligations déjà acquis avant cette résiliation.",
    ],
  },
  {
    title: '12. Droit Applicable et Litiges',
    content: [
      "Les présentes CGU sont régies par le droit en vigueur. Tout litige relatif à leur interprétation ou à leur exécution relève de la compétence des tribunaux compétents.",
      "Avant tout recours judiciaire, les parties s'engagent à rechercher une solution amiable.",
    ],
  },
]
</script>
