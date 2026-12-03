******

### Historique des versions

******

# v2.1.4

###### 2026/12/03

* `Correctif` Lorsque l'apparence du plugin diffère de celle du système (par exemple un système clair et le plugin qui suit un AutoJs6 sombre), un démarrage à froid affichait d'abord le mode et la langue du système, puis basculait vers ceux du plugin. Le plugin retient désormais la dernière langue, le dernier mode et la dernière couleur de thème d'AutoJs6, si bien que le premier écran d'un démarrage à froid les utilise déjà; sur Android 12 et versions ultérieures, il indique aussi son apparence au système, si bien qu'à partir du deuxième lancement après l'installation l'écran de démarrage l'utilise d'emblée (sur Android 11 et versions antérieures, l'écran de démarrage suit toujours le système)
* `Correctif` En mode clair, les menus déroulants des barres d'outils de l'écran principal et du lecteur affichaient du texte blanc sur fond clair, presque illisible; en mode sombre, les cases cochées et les boutons radio du menu déroulant du lecteur étaient trop sombres. Les menus utilisent désormais des couleurs de fond et de texte neutres, et les contrôles cochés la couleur sarcelle du plugin
* `Amélioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

# v2.1.3

###### 2026/11/19

* `Amélioration` La page Historique des versions se développe et se réduit par version: une version réduite affiche sa date et le nombre d'entrées par catégorie, une version développée ne nomme chaque catégorie qu'une fois; toutes les versions peuvent être développées ou réduites d'un coup, la plus récente s'ouvre développée et le sous-titre affiche le nom du plugin
* `Amélioration` Réécriture des instructions affichées dans le Centre des plugins en cinq parties: prise en main, fonctionnalités principales, utilisation dans les scripts, prérequis et questions fréquentes
* `Dépendance` Ajout de Jetpack Compose BOM 2026.09.00 (page Historique des versions)
* `Dépendance` Mise à niveau des plugins de compilation partagés version 1.9.0 -> 1.9.7

# v2.1.2

###### 2026/11/07

* `Correctif` Dans le gestionnaire de fichiers d'AutoJs6, l'option "Lire l'EPUB" de ce plugin ne s'affiche plus sous la forme "3-Folio EPUB" dans les autres langues de l'interface
* `Amélioration` Dans l'interface en anglais, l'option de lecture de ce plugin dans le gestionnaire de fichiers d'AutoJs6 s'appelle désormais "Read EPUB" au lieu de porter le même nom que le sous-menu "3-Folio EPUB"

# v2.1.1

###### 2026/11/07

* `Amélioration` Le gestionnaire de fichiers d'AutoJs6 regroupe les options de menu de ce plugin dans le sous-menu "3-Folio EPUB", nommé comme dans le Centre des plugins (AutoJs6 6.8.1 ou ultérieur requis)

# v2.1.0

###### 2026/10/21

* `Fonctionnalité` Accès aux livres et au lecteur EPUB depuis des applications signées indépendamment
* `Correctif` Le lecteur piloté par script ne pouvait pas ouvrir un livre après une recréation liée au thème pendant le chargement

# v2.0.1

###### 2026/10/17

* `Correctif` Dans l'interface en arabe, 3-Folio EPUB ne s'affiche plus à l'envers sous la forme Folio EPUB-3
* `Amélioration` Les icônes du centre de plugins utilisent les tailles, positions, images claires et sombres et fonds circulaires réglés dans Icon Studio, avec les sources et paramètres permettant de les reproduire
* `Amélioration` Les icônes des informations d'application Android utilisent les illustrations et les fonds clairs et sombres d'Icon Studio, en conservant les images transparentes du centre de plugins et les choix du lanceur

# v2.0.0

###### 2026/10/03

* `Note` Renommé 3-Folio EPUB avec le nouveau paquet io.github.supermonster003.autojs6.plugin.three.folio.epub. Installation distincte sans migration automatique des réglages, livres récents ou annotations de Readium EPUB Reader. AutoJs6 5318 ou ultérieur requis
* `Fonctionnalité` Choix de l'icône du lanceur dans les paramètres: adaptative claire, adaptative sombre, adaptative automatique (par défaut) ou fond transparent. Les couleurs automatiques et la transparence dépendent du lanceur, qui peut garder les icônes en cache ou ajouter un fond. Certains raccourcis doivent parfois être ajoutés à nouveau après le changement
* `Fonctionnalité` Réglages unifiés de langue, mode nuit, couleur du thème et icône du lanceur, avec confirmation, 16 couleurs prédéfinies et aperçu HEX/RGB. Par défaut, l'apparence suit AutoJs6 et utilise un repli sûr si l'hôte est indisponible
* `Fonctionnalité` L'apparence de l'application reste indépendante des couleurs de lecture
* `Correctif` Les réglages d'apparence ne figent plus l'orientation et la taille de la fenêtre du lecteur, ce qui permet la mise à jour du mode paysage et des doubles pages automatiques lors de la rotation
* `Correctif` Revenir au lecteur pendant l'enregistrement des préférences ne remplace plus le choix en attente par les anciennes valeurs du disque, y compris lors de la migration du mode de défilement
* `Amélioration` Surfaces grises neutres et commandes et dialogues Material 3 lisibles aux couleurs du thème, avec espacement, icônes linéaires et séparateurs cohérents. L'icône automatique devient le choix par défaut; les mises à jour préservent les choix explicites et corrigent les entrées en double
* `Amélioration` Taille visuelle harmonisée des icônes du lanceur et du Centre de plugins, avec des fonds transparents et des motifs noirs, blancs ou gris neutres

# v1.1.0

###### 2026/09/21

* `Note` 1.1.0 clôt la feuille de route P9 (surlignages, notes et export) : la liseuse surligne et annote le texte sélectionné, liste les surlignages dans un panneau et les exporte en Markdown ; la version 2 du contrat EPUB permet aux hôtes qui la portent de lire les surlignages avec `book.annotations()` et de recevoir des événements `highlight`, tandis qu'AutoJs6 6.8.0 (build 5282) continue de fonctionner avec la version 1 du contrat
* `Fonctionnalité` Surlignages et notes dans le lecteur (feuille de route P9.2): la barre de sélection de texte surligne le passage avec la dernière couleur choisie ou ouvre l'éditeur de note (surlignage / soulignement, cinq couleurs, note); les surlignages s'affichent dans la page et un appui rouvre leur éditeur; le panneau "Surlignages et notes" les liste par chapitre dans l'ordre de lecture avec aller à / modifier / supprimer / tout effacer; la page des réglages affiche et efface les surlignages enregistrés
* `Fonctionnalité` Export des surlignages et des notes d'un livre en Markdown (feuille de route P9.3): le bouton d'export du panneau partage le texte via la feuille de partage du système ou enregistre un fichier `.md` à l'endroit choisi dans le sélecteur de documents; le document liste le titre, les auteurs et les chapitres dans l'ordre de lecture avec chaque passage, sa note et l'heure
* `Fonctionnalité` Version 2 du contrat EPUB pour les hôtes (feuille de route P9.4): `IEpubBook.getAnnotations` liste les surlignages et notes d'un livre dans l'ordre de lecture, page par page, et une session du lecteur envoie un événement `highlight` quand l'un d'eux est ajouté, modifié ou supprimé; le plugin garde la version 1 comme base annoncée, indique la version 2 dans `epubMaxContractVersion`, répond à chaque livre et session avec la version portée par la requête d'ouverture de l'hôte, et les hôtes de version 1 (AutoJs6 6.8.0 build 5282) ne voient aucun changement
* `Dépendance` Ajout de `androidx.room:room-runtime` 2.8.1 (la base de données des surlignages et des notes, feuille de route D4 / P9); `room-compiler` ne s'exécute que via KSP à la compilation
* `Dépendance` Mise à niveau de `epub-api.aar` vers la version publiée du contrat EPUB version 2 (module hôte `plugin-api/epub-api`; le commit hôte d'origine et l'empreinte sont consignés dans `libs/README.md` et `locks/host-api-aars.lock`)

# v1.0.0

###### 2026/09/21

* `Note` Première version : 1.0.0 clôt les phases P0 à P8 de la feuille de route (liseuse, préférences et polices, recherche et signets, lecture à voix haute, entrée autonome, contrat de l'hôte, API de script `epub`, robustesse et porte de publication) ; l'API de script `epub` et les scripts d'exemple sont livrés avec AutoJs6 6.8.0 (build 5282) ; les surlignages, les notes et l'export suivront dans 1.1.0 (feuille de route P9)
* `Fonctionnalité` Un bouton principal `Lire l'EPUB` et une action de menu pour les fichiers `.epub` dans le gestionnaire de fichiers d'AutoJs6 (ID de plugin `readium-epub-reader`, Explorer Action v2); les fichiers portant l'extension `.epub` que l'hôte signale comme `application/zip` sont aussi acceptés
* `Fonctionnalité` Base de la liseuse : les livres EPUB 2 et EPUB 3 sont rendus par le navigateur Readium, avec une table des matières et des liens externes confirmés
* `Fonctionnalité` Mémoire de la position de lecture : la dernière position de chaque livre est enregistrée sous l'empreinte de son contenu (clé rapide à l'ouverture, puis SHA-256 du fichier complet) et restaurée à l'ouverture suivante ; `Reprendre au début` l'efface
* `Fonctionnalité` Interface de la liseuse : titre du livre et chapitre courant dans la barre d'outils, barre de progression avec position synthétique et pourcentage, mode immersif par un appui au centre, zones d'appui et touches de volume pour tourner les pages, bascule du mode défilement
* `Fonctionnalité` Panneau de préférences de lecture : taille du texte, police, interligne, marges, espacement des paragraphes, alignement, césure, styles de l'éditeur, nombre de colonnes et mise en page paginée ou défilante s'appliquent immédiatement et sont mémorisés pour tous les livres ; thèmes clair, sépia et sombre plus `Suivre l'hôte`, la barre d'outils et les barres système prenant les couleurs du thème
* `Fonctionnalité` Import de polices : les fichiers TTF et OTF choisis avec le sélecteur de documents du système sont validés (signature SFNT, table `name`, 20 Mo par fichier, 10 polices), stockés en privé sous `files/fonts/<sha256>` et fournis au navigateur Readium sous forme de déclarations `@font-face` ; les polices importées apparaissent dans le panneau de préférences à côté des polices intégrées et peuvent y être supprimées
* `Fonctionnalité` Livres CJK verticaux et de droite à gauche : le sens de lecture suit la publication (les zones d'appui s'inversent pour les livres de droite à gauche), les livres japonais / chinois à progression de page de droite à gauche s'affichent verticalement via Readium CSS, une préférence `Sens du texte` force le texte horizontal ou vertical, et le sens de mise en page de l'interface reste indépendant du livre
* `Fonctionnalité` Livres à mise en page fixe : `Page x sur N` dans la barre de progression, une préférence `Double page` (auto = deux pages en paysage, une page, deux pages) avec les préférences de texte masquées, et le zoom par pincement de Readium
* `Fonctionnalité` Recherche plein texte : l'entrée `Rechercher` de la barre d'outils ouvre un panneau de résultats chargés 50 par 50 (jusqu'à 500), groupés par chapitre avec leur contexte ; toucher un résultat y mène et la surligne sur la page, avec précédent / suivant dans une barre au-dessus de la progression
* `Fonctionnalité` Signets : une icône de la barre d'outils ajoute ou retire un signet pour la page courante (avec le chapitre et un extrait du texte), et un panneau `Signets` les liste du plus récent au plus ancien avec saut, suppression et tout effacer ; ils sont conservés par livre (jusqu'à 500) à côté de la position de lecture
* `Fonctionnalité` Commandes de lecture : les zones de toucher peuvent être désactivées ou réglées sur gauche / droite ou haut / bas, les claviers physiques tournent les pages avec les flèches, les touches page et l'espace, et le texte sélectionné propose copier, partager, recherche web et les applications de traitement de texte du système
* `Fonctionnalité` Liens : les liens internes au livre s'ouvrent dans la liseuse et la touche retour ramène à l'endroit précédent, les notes de bas de page et de fin s'ouvrent dans une boîte de dialogue, et les liens externes s'ouvrent après confirmation ou, au choix, directement dans le navigateur ; les liens d'autres schémas sont refusés
* `Fonctionnalité` Images : toucher une image l'ouvre en plein écran avec sa légende
* `Fonctionnalité` Lecture à voix haute : le menu déroulant lit le livre depuis la page actuelle avec le moteur de synthèse vocale du système, surligne la phrase lue et tourne les pages ; une barre sous la page et une notification multimédia proposent lecture / pause, phrase précédente / suivante et arrêt, les boutons du casque fonctionnent, la vitesse, la hauteur, la langue et la voix sont réglables, la lecture continue écran éteint et s'arrête à la fermeture de la liseuse
* `Fonctionnalité` Minuteur de sommeil pour la lecture à voix haute (15 / 30 / 60 minutes ou la fin du chapitre), interrupteur pour garder l'écran allumé et `Continuer en arrière-plan` (désactivé par défaut) : une fois activé, la voix continue après la fermeture de la liseuse jusqu'à la fin du livre ou du minuteur, la notification permet de mettre en pause, d'arrêter ou de rouvrir le livre à la phrase lue, et rouvrir le même livre reprend la voix là où elle en est ; la position de lecture est enregistrée quand une voix en arrière-plan s'arrête
* `Fonctionnalité` Les livres sont lus sur place à travers le descripteur de fichier accordé, avec des lectures positionnelles ; rien n'est copié ni extrait vers le stockage
* `Fonctionnalité` Interface, instructions, README et changelog en 10 langues
* `Fonctionnalité` Lanceur autonome : l'icône de l'application ouvre une grille des livres récents (couverture, titre, auteur, progression et dernière lecture, jusqu'à 100) et un bouton `Ouvrir un EPUB` qui choisit un livre avec le sélecteur de documents du système ; les livres choisis conservent une autorisation de lecture persistante et se rouvrent depuis la grille, un livre dont le fichier a disparu est marqué indisponible, et un appui long retire un livre et libère son autorisation
* `Fonctionnalité` Ouverture depuis d'autres applications : les gestionnaires de fichiers, navigateurs et applications de courrier peuvent confier un EPUB `content://` à la liseuse via `ACTION_VIEW` ; le livre s'ouvre comme les autres mais n'apparaît pas dans le lanceur, sauf si `Ajouter aux livres récents` dans le menu de débordement parvient à conserver l'accès accordé par l'expéditeur (il refuse sinon) ; les chemins `file://`, les requêtes sans autorisation de lecture et les dossiers sont rejetés
* `Fonctionnalité` Page de réglages et historique des versions : le menu du lanceur et le menu de débordement de la liseuse ouvrent une page de réglages pour le thème, les zones de toucher, les touches de volume, la vitesse, la hauteur et le minuteur de sommeil par défaut de la lecture à voix haute, les liens externes et les données conservées par le plugin (positions de lecture, livres récents, polices importées, préférences, chacune effacée après confirmation), avec une section À propos, l'historique des versions intégré et une vérification manuelle des mises à jour qui n'interroge GitHub qu'au toucher et ouvre la page de la version dans le navigateur (aucun téléchargement, `Ignorer cette version` mémorisé)
* `Fonctionnalité` Service de capacités EPUB pour l'hôte AutoJs6 (feuille de route P5.2) : le service Binder `org.autojs.plugin.EPUB` ouvre un livre à partir du descripteur en lecture seule de l'hôte et répond avec les métadonnées, la table des matières, l'ordre de lecture, le texte des chapitres (texte brut ou Markdown léger, paginé), les ressources via un tube, la recherche plein texte et le nombre de positions ; au plus 8 livres sont ouverts à la fois, un livre inactif se ferme après 5 minutes, chaque requête est bornée et seul l'hôte AutoJs6 peut appeler le service
* `Fonctionnalité` Session de lecture pilotée par l'hôte sur le contrat EPUB (feuille de route P5.3) : `openReader` ouvre le livre, émet un jeton de session à usage unique et laisse le lancement à l'hôte, qui démarre explicitement l'Activity du lecteur avec ce jeton ; la session signale ensuite les événements `open`, `progress` (au plus toutes les 500 ms), `bookmark`, `error` et `close` avec une seule génération et une séquence strictement croissante, accepte `goTo` (locator, href ou progression), `navigate` (page ou chapitre), `setPreferences` (le sous-ensemble de préférences du contrat ; les clés inconnues sont signalées, pas appliquées), `getBookmarks` et `getState`, remplace une session antérieure, se ferme après 60 s si aucun lecteur ne la réclame, et un `close` de l'hôte laisse le lecteur ouvert sauf demande explicite
* `Correctif` Avertissements de lecture SDK XML v4 avec AGP 9.1 et contrôles d'alignement natif des APK déclenchés par erreur lors de l'assemblage des tests unitaires JVM, avec les plugins de compilation partagés 1.8.3
* `Correctif` Un échec d'écriture de la progression (dossier du livre supprimé, stockage non inscriptible) ne fait plus planter le lecteur ; cet enregistrement est perdu et la lecture continue
* `Correctif` Le lecteur ne meurt plus avec l'hôte lorsque AutoJs6 est arrêté ou mis à jour pendant la lecture de son fournisseur de réglages ; cette lecture échoue simplement et la langue / le mode nuit de l'hôte ne sont pas appliqués
* `Correctif` Une session de l'hôte dont l'intent de lancement atteint un lecteur déjà au sommet de sa tâche (livraison single-top, par exemple après qu'un script a laissé le lecteur ouvert) s'ouvre désormais dans un nouveau lecteur au lieu d'attendre sans être réclamée jusqu'au délai de 60 s ; le lecteur précédent se termine comme s'il était remplacé (feuille de route P6.2)
* `Correctif` Un livre dont le XML NCX / OPF est tronqué ou malformé échoue désormais de façon sûre : le service répond `PARSE_FAILED` et le lecteur affiche son panneau d'échec d'ouverture, au lieu du code `INTERNAL` ou d'un plantage dû à l'`AssertionError` levée par l'analyseur XML de Readium (feuille de route P7.1)
* `Correctif` Une page de `search` est limitée à 50 s côté plugin et répond `TIMEOUT` lorsque la requête ne correspond qu'à la fin d'un livre énorme (50 000 ressources), de sorte que le thread Binder ne reste plus occupé au-delà du délai d'appel de 60 s de l'hôte lui-même (feuille de route P7.1)
* `Correctif` Chaque WebView de page que Readium crée dans le lecteur porte désormais une frontière en plus des réglages propres de Readium : aucun accès au système de fichiers ni aux fournisseurs de contenu et les deux commutateurs d'origine croisée pour les file URL désactivés, tandis que JavaScript reste activé pour Readium (feuille de route D6) ; la revue des frontières du WebView, du conteneur et des composants est consignée dans `docs/dev/security-boundaries.md` (feuille de route P7.2)
* `Correctif` Si le processus du lecteur meurt d'une exception non interceptée, la position de lecture courante est d'abord écrite sur le disque, de façon synchrone, avant que la gestion de plantage du système n'intervienne ; le plugin lui-même n'écrit aucun journal et ne plante aucun arbre Timber, si bien qu'aucun titre, chemin ou texte de livre n'atteint jamais logcat (feuille de route P7.7)
* `Correctif` Choisir une collection TrueType ou OpenType (`.ttc` / `.otc`) comme police de lecture signale désormais que les collections de polices ne sont pas prises en charge, au lieu de déclarer que le fichier n'est pas une police ; trouvé en exécutant la matrice de compatibilité appareil x scénario consignée dans `docs/dev/compatibility-matrix.md` (feuille de route P7.3)
* `Correctif` Accessibilité : les quatre curseurs du panneau des préférences de lecture (taille du texte, marges de page, hauteur de ligne, espacement des paragraphes) portent désormais des libellés qu'un lecteur d'écran peut énoncer, et la barre d'outils du lecteur grandit avec les grandes tailles de police du système au lieu de rogner le sous-titre du chapitre ; un audit instrumentation des libellés, des cibles tactiles de 48 dp, de l'échelle de police 1.3x, du mode nuit, du RTL forcé, de la pagination au clavier et du mode paysage l'étaye (feuille de route P7.6)
* `Correctif` La lecture à voix haute n'attend plus indéfiniment un moteur vocal qui ne termine jamais son initialisation (le Google TTS sans données vocales de l'émulateur API 24 fait exactement cela) : après 20 secondes, le lecteur signale qu'aucun moteur n'est utilisable et revient au repos, et une session qui arriverait plus tard est fermée (feuille de route P7.3)
* `Amélioration` Taille de l'APK release : le lecteur DiViNa que Readium embarque dans les assets du navigateur (427 Ko, jamais utilisé par un lecteur EPUB) est exclu des assets fusionnés et la règle keep globale du paquet du plugin disparaît, si bien que R8 réduit aussi les classes propres du plugin ; l'APK release passe de 3 922 786 o après P5 à 3 328 220 o (feuille de route P7.5, détails dans `docs/dev/release-size.md`)
* `Dépendance` Ajout de Readium Kotlin Toolkit 3.4.0 (`readium-shared`, `readium-streamer`, `readium-navigator`, `readium-navigator-media-tts`)
* `Dépendance` Ajout de `androidx.media3:media3-session` 1.11.0 (déjà apporté par `readium-navigator-media-tts` ; déclaré directement pour le service de premier plan de lecture à voix haute)
* `Dépendance` Ajout de `org.jsoup:jsoup` 1.23.2 (déjà apporté par `readium-shared` ; déclaré directement pour l'extraction du texte des chapitres du service EPUB)
