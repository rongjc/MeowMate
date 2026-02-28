package com.meowmate.data.repository

import com.meowmate.data.model.CatBehavior
import com.meowmate.data.model.CatSound
import com.meowmate.data.model.KnowledgeArticle

class CatDataRepository {

    fun getKnowledgeArticles(): List<KnowledgeArticle> = listOf(
        // Health
        KnowledgeArticle(
            id = "h1",
            title = "Annual Vet Checkups",
            category = "Health",
            emoji = "📞",
            content = "Cats should visit the vet at least once a year for a comprehensive exam. Senior cats (7+) benefit from biannual visits. Regular checkups catch issues early, including dental disease, which affects 70% of cats by age 3. Your vet will check weight, teeth, eyes, ears, and may recommend bloodwork for older cats."
        ),
        KnowledgeArticle(
            id = "h2",
            title = "Recognizing Pain in Cats",
            category = "Health",
            emoji = "😔",
            content = "Cats are masters at hiding pain. Signs include: hiding more than usual, changes in grooming (over-grooming or neglecting), altered facial expression (squinted eyes, flattened ears), reduced activity, changes in litter box habits, or sudden aggression. If you notice these signs, consult your vet promptly."
        ),
        KnowledgeArticle(
            id = "h3",
            title = "Dental Health Essentials",
            category = "Health",
            emoji = "🦷",
            content = "Dental disease is the most common health problem in cats. Start brushing teeth early with cat-safe toothpaste. Dental treats and water additives help too. Signs of dental problems: bad breath, pawing at mouth, difficulty eating, drooling. Professional cleanings under anesthesia are sometimes necessary."
        ),
        KnowledgeArticle(
            id = "h4",
            title = "Vaccination Schedule",
            category = "Health",
            emoji = "💉",
            content = "Core vaccines for cats include FVRCP (feline viral rhinotracheitis, calicivirus, panleukopenia) and rabies. Kittens get a series starting at 6-8 weeks, with boosters at 1 year, then every 1-3 years. Indoor cats still need vaccines. Non-core vaccines (FeLV, FIV) depend on lifestyle risk."
        ),
        // Behavior
        KnowledgeArticle(
            id = "b1",
            title = "Why Cats Knock Things Over",
            category = "Behavior",
            emoji = "💪",
            content = "That satisfying push of objects off tables is intentional! Cats knock things over to: test if objects are alive (prey testing), get your attention, satisfy curiosity about physics, or simply because it's fun. Their paws are highly sensitive and they enjoy the tactile and visual feedback. Give them puzzle toys to redirect this behavior."
        ),
        KnowledgeArticle(
            id = "b2",
            title = "The Truth About Zoomies",
            category = "Behavior",
            emoji = "🏃",
            content = "Frenetic Random Activity Periods (FRAPs), or \"zoomies\", are sudden bursts of energy. They occur most often at dawn and dusk (cats' natural hunting times), after using the litter box, after periods of inactivity, or when overstimulated. It's normal and healthy — just make sure your home is safe for these sprints!"
        ),
        KnowledgeArticle(
            id = "b3",
            title = "Slow Blink Communication",
            category = "Behavior",
            emoji = "👀",
            content = "The slow blink is cat language for \"I love you\" and \"I trust you\". When a cat slowly closes and opens their eyes at you, they're expressing contentment and affection. You can slow blink back to communicate the same! Research by Dr. Karen McComb showed cats respond positively to humans who slow blink at them."
        ),
        // Nutrition
        KnowledgeArticle(
            id = "n1",
            title = "Wet vs. Dry Food Debate",
            category = "Nutrition",
            emoji = "🍲",
            content = "Cats are obligate carnivores with a low thirst drive — they evolved to get moisture from prey. Wet food (70-80% moisture) supports urinary and kidney health. Dry food is convenient and may help dental health. Many vets recommend a mix: wet food as the primary diet with some dry for enrichment. Always ensure fresh water is available."
        ),
        KnowledgeArticle(
            id = "n2",
            title = "Foods Toxic to Cats",
            category = "Nutrition",
            emoji = "☠️",
            content = "Never feed cats: onions, garlic, chives (destroy red blood cells), grapes/raisins (kidney failure), chocolate and caffeine (cardiac and nervous system effects), alcohol, xylitol (sweetener), raw dough, macadamia nuts, or cooked bones. Also avoid giving too much tuna (mercury) or liver (vitamin A toxicity). When in doubt, don't feed it."
        ),
        KnowledgeArticle(
            id = "n3",
            title = "Taurine: The Essential Amino Acid",
            category = "Nutrition",
            emoji = "💗",
            content = "Unlike dogs, cats cannot synthesize taurine and must get it from their diet. Taurine deficiency causes dilated cardiomyopathy (heart disease), retinal degeneration leading to blindness, and reproductive issues. All commercial cat foods are now fortified with taurine. This is why dogs cannot eat cat food long-term, and cats should not eat dog food."
        ),
        // Breeds
        KnowledgeArticle(
            id = "br1",
            title = "Persian Cats: Pros & Cons",
            category = "Breeds",
            emoji = "🐱",
            content = "Persians are known for their luxurious coats and calm temperament. Pros: gentle, quiet, good apartment cats, beautiful appearance. Cons: require daily brushing, prone to brachycephalic issues (breathing problems due to flat face), polycystic kidney disease (PKD), tear duct overflow. Regular eye cleaning and annual PKD screening recommended."
        ),
        KnowledgeArticle(
            id = "br2",
            title = "Maine Coon: Gentle Giants",
            category = "Breeds",
            emoji = "🦡",
            content = "Maine Coons are one of the largest domestic cat breeds, with males averaging 13-18 lbs. Known as \"dog-like cats\", they're sociable, playful, and often enjoy water. They're prone to hypertrophic cardiomyopathy (HCM) — annual cardiac screening is recommended. Their thick coats need regular brushing but are less prone to matting than Persians."
        ),
        // Fun Facts
        KnowledgeArticle(
            id = "f1",
            title = "Cats Sleep 12-16 Hours Daily",
            category = "Fun Facts",
            emoji = "💤",
            content = "Cats are crepuscular (most active at dawn and dusk) and sleep an average of 12-16 hours per day. This isn't laziness — it's evolutionary. As predators, they conserve energy for explosive bursts needed for hunting. Senior cats and kittens sleep even more. If your cat sleeps more than usual AND shows other symptoms, consult a vet."
        ),
        KnowledgeArticle(
            id = "f2",
            title = "Cats Have a Third Eyelid",
            category = "Fun Facts",
            emoji = "👁️",
            content = "The nictitating membrane, or third eyelid, is a transparent/translucent layer that moves horizontally across the eye. It protects the eye and keeps it moist. You might see it when your cat is tired, sick, or just waking up. Persistent third eyelid showing can indicate illness (Haw's syndrome) and warrants a vet visit."
        ),
        KnowledgeArticle(
            id = "f3",
            title = "Each Cat's Nose Print is Unique",
            category = "Fun Facts",
            emoji = "👃",
            content = "Just like human fingerprints, each cat's nose leather has a unique pattern of bumps and ridges. The pattern remains the same throughout a cat's life. While not commonly used for ID purposes, nose prints are theoretically as unique as fingerprints. Scientists have studied this to potentially use nose prints for cat identification programs."
        ),
        // Care
        KnowledgeArticle(
            id = "c1",
            title = "Litter Box Rules: The Golden Ratio",
            category = "Care",
            emoji = "📦",
            content = "The golden rule: one litter box per cat, plus one extra. So 2 cats = 3 boxes. Place them in different locations — cats don't want to travel far to toilet and don't want their food near their box. Scoop daily, change litter weekly (or more for clumping). Most cats prefer unscented, fine-grained clumping litter, and covered vs. uncovered is individual preference."
        ),
        KnowledgeArticle(
            id = "c2",
            title = "Enrichment for Indoor Cats",
            category = "Care",
            emoji = "🏠",
            content = "Indoor cats need environmental enrichment to stay mentally healthy. Provide: vertical space (cat trees, shelves), window perches for bird watching, puzzle feeders, rotation of toys, hiding spots, and daily interactive play sessions (10-15 minutes). Consider a catio or safe outdoor access if possible. Two cats often entertain each other better than a single cat."
        ),
        KnowledgeArticle(
            id = "c3",
            title = "Introducing a New Cat",
            category = "Care",
            emoji = "🤝",
            content = "Never toss a new cat directly in with your resident cat. Use the \"scent swapping\" method: keep new cat in a separate room for 1-2 weeks. Swap bedding, feed on opposite sides of a door, then use baby gates before full introduction. The whole process can take 2-8 weeks. Hissing initially is normal. Go at the cats' pace, not yours."
        ),
        KnowledgeArticle(
            id = "c4",
            title = "Microchipping Your Cat",
            category = "Care",
            emoji = "📲",
            content = "A microchip is a permanent ID about the size of a grain of rice, implanted under the skin. It's not GPS — it's read by a scanner at shelters and vet offices. Most countries mandate microchipping. Register your chip with your contact info and update it when you move. Microchipping is the single best way to be reunited with a lost cat."
        ),
        KnowledgeArticle(
            id = "c5",
            title = "Safe Indoor Plants for Cats",
            category = "Care",
            emoji = "🌱",
            content = "Many popular plants are toxic to cats: lilies (highly toxic, even pollen causes kidney failure), pothos, philodendron, aloe vera, jade plant, and sago palm. Safe alternatives: spider plant, Boston fern, calathea, orchids, air plants (tillandsia), catnip, and cat grass. Always check ASPCA's toxic plant database before bringing any plant home."
        )
    )

    fun getCatSounds(): List<CatSound> = listOf(
        CatSound(
            id = "meow",
            name = "Meow",
            emoji = "🗣️",
            meaning = "Communication with humans",
            description = "The classic meow is almost exclusively used to communicate with humans — adult cats rarely meow at each other. Each cat develops a unique meow vocabulary with their owner. A short meow is a greeting; multiple meows = excitement; a mid-pitch meow = a request; a long, drawn-out meow = a demand.",
            whenHeard = "Greetings, requests for food/attention, acknowledgment",
            howToRespond = "Acknowledge your cat! Talk back to them. This reinforces communication and strengthens your bond.",
            waveform = "▁▃▅▇▅▃▁"
        ),
        CatSound(
            id = "purr",
            name = "Purr",
            emoji = "😊",
            meaning = "Contentment, self-soothing, healing",
            description = "Purring is produced by rapid movement of the laryngeal muscles, causing air to vibrate at 25-150 Hz. While usually indicating contentment, cats also purr when stressed, sick, or injured — it's self-soothing. Remarkably, the 25-50 Hz frequency range has been shown to promote bone healing and reduce pain.",
            whenHeard = "When relaxed and content, nursing kittens, sometimes when stressed or sick",
            howToRespond = "Enjoy the moment! Purring is generally a positive sign. If combined with hiding or appetite loss, check with your vet.",
            waveform = "▃▃▃▃▃▃▃"
        ),
        CatSound(
            id = "hiss",
            name = "Hiss",
            emoji = "😠",
            meaning = "Fear, threat, warning",
            description = "A hiss is an involuntary reflex — a cat opens its mouth and rapidly expels air, mimicking a snake. It means \"back off\" or \"I'm scared\". Hissing is defensive, not offensive — a cat that hisses is a frightened cat, not necessarily an aggressive one.",
            whenHeard = "Meeting unfamiliar animals, when in pain, feeling cornered, during overstimulation",
            howToRespond = "Give space immediately. Never punish hissing — it's communication. Let the cat calm down in a safe place.",
            waveform = "▇▇▇▇▇▇▇"
        ),
        CatSound(
            id = "chirp",
            name = "Chirp / Trill",
            emoji = "🐦",
            meaning = "Excitement, greeting, invitation",
            description = "Chirping is a short, birdlike sound often made when watching prey (birds, squirrels). It may be a frustrated hunting response or mimicry of prey. Trilling is a rolling, melodic sound mothers use to call kittens, and adult cats use to greet favored humans.",
            whenHeard = "Watching birds/prey through windows, greeting beloved humans",
            howToRespond = "Trill back! It's a positive, friendly sound. Your cat is happy to see you.",
            waveform = "▁▅▁▅▁▅▁"
        ),
        CatSound(
            id = "chatter",
            name = "Chatter",
            emoji = "🥸",
            meaning = "Predatory frustration",
            description = "A rapid jaw chattering sound, often accompanied by a twitching tail, when watching unreachable prey. Theories include: practice of the killing bite, extreme excitement/frustration, or an attempt to mimic prey sounds. It's harmless and fascinating to watch.",
            whenHeard = "Watching birds or squirrels through glass, when unable to catch prey",
            howToRespond = "Provide interactive hunting toys to redirect this energy. Window bird feeders give cats great entertainment!",
            waveform = "▇▁▇▁▇▁▇"
        ),
        CatSound(
            id = "growl",
            name = "Growl",
            emoji = "😡",
            meaning = "Serious warning, do not approach",
            description = "A low, guttural sound that's a serious warning. Unlike hissing (fear-based), growling can precede offensive aggression. A growling cat means business — they're highly agitated and may attack.",
            whenHeard = "Serious threat, resource guarding, pain, territorial disputes",
            howToRespond = "Back away slowly. Do not stare (it's challenging). Remove the trigger if possible. Do not punish.",
            waveform = "▇▇▇▅▅▅▃"
        ),
        CatSound(
            id = "yowl",
            name = "Yowl",
            emoji = "😱",
            meaning = "Distress, mating call, territorial",
            description = "A long, drawn-out moan/howl. In unneutered cats, this is often a mating call. In neutered cats, yowling can indicate cognitive dysfunction (especially in senior cats, like dementia), pain, or disorientation. Sudden yowling in a previously quiet cat warrants a vet visit.",
            whenHeard = "Mating behavior (unspayed/unneutered), senior cat confusion, pain",
            howToRespond = "If your neutered cat suddenly yowls frequently, consult a vet — it can signal medical issues.",
            waveform = "▁▃▇▇▇▃▁"
        ),
        CatSound(
            id = "spit",
            name = "Spit",
            emoji = "💥",
            meaning = "Extreme fear or surprise",
            description = "A sudden, explosive sound — like a super-charged hiss. It's an involuntary startle response, usually when a cat is suddenly frightened or surprised. Unlike a hiss (which is deliberate), a spit just happens.",
            whenHeard = "Sudden fright, unexpected touch when sleeping, extreme stress",
            howToRespond = "Give space immediately. The cat was startled. Let them calm down before approaching.",
            waveform = "▁▁▁▇▁▁▁"
        ),
        CatSound(
            id = "snarl",
            name = "Snarl",
            emoji = "😾",
            meaning = "Imminent attack warning",
            description = "A combination of growl and hiss with teeth displayed. This is a last-resort warning before a cat attacks. A snarling cat has gone past fear and is ready to defend itself with all its might.",
            whenHeard = "Cornered with no escape, extreme pain, being restrained against will",
            howToRespond = "Stop all interaction immediately. Create an escape route for the cat. Do not attempt to handle until fully calm.",
            waveform = "▇▇▅▇▇▅▇"
        ),
        CatSound(
            id = "silent_meow",
            name = "Silent Meow",
            emoji = "🤫",
            meaning = "Intimate communication, special bond",
            description = "The cat opens its mouth as if to meow, but no (audible) sound comes out. Cats can produce ultrasonic frequencies humans can't hear. The silent meow is often directed at trusted humans and is considered a sign of deep trust and affection — your cat is speaking their most personal language with you.",
            whenHeard = "One-on-one moments with trusted humans, asking for something special",
            howToRespond = "Silent meow back! This is a special form of communication between you and your cat. Cherish it.",
            waveform = "▁▁▁▁▁▁▁"
        )
    )

    fun getCatBehaviors(): List<CatBehavior> = listOf(
        CatBehavior(
            id = "slow_blink",
            name = "Slow Blink",
            emoji = "👀",
            mood = "Happy",
            meaning = "\"I love you\" / \"I trust you\" / \"I am at peace\"",
            context = "When your cat makes eye contact and slowly closes and reopens their eyes, they are expressing trust and affection. This is sometimes called a \"cat kiss\". Try slow blinking back — research shows cats respond positively."
        ),
        CatBehavior(
            id = "kneading",
            name = "Kneading",
            emoji = "🫴",
            mood = "Relaxed",
            meaning = "Contentment, marking territory, self-soothing",
            context = "Kneading (\"making biscuits\") is a behavior from kittenhood when kittens knead their mother's belly to stimulate milk. Adult cats knead when very relaxed and happy, often on soft surfaces or their favorite humans. Scent glands in the paws also mark the kneaded object."
        ),
        CatBehavior(
            id = "tail_up",
            name = "Tail Straight Up",
            emoji = "📏",
            mood = "Happy",
            meaning = "Confident greeting, \"I'm happy to see you!\"",
            context = "A tail held high, sometimes with a slight curl at the tip, is one of the most positive cat signals. It's how cats greet each other and their favorite humans. If the tail vibrates rapidly while upright, your cat is VERY excited to see you!"
        ),
        CatBehavior(
            id = "bunting",
            name = "Bunting (Head Rubbing)",
            emoji = "💆",
            mood = "Affectionate",
            meaning = "Claiming you as family, affection, scent marking",
            context = "When a cat rubs their face, chin, or head against you, they're depositing pheromones from facial scent glands. This is called \"bunting\" and is a sign of deep affection. Cats only bunt objects and beings they consider safe and belonging to their social group."
        ),
        CatBehavior(
            id = "belly_show",
            name = "Showing Belly",
            emoji = "🐾",
            mood = "Trusting",
            meaning = "Trust display — NOT necessarily an invitation to pet!",
            context = "A cat showing its belly is exposing its most vulnerable area — this is a huge trust signal. However, it is NOT always an invitation to touch! Many cats will grab and bite if you touch their belly (belly trap!). Some cats enjoy belly rubs, others don't. Learn your individual cat's preference."
        ),
        CatBehavior(
            id = "tail_puff",
            name = "Puffed Tail",
            emoji = "💨",
            mood = "Scared",
            meaning = "Fear or excitement — trying to appear larger",
            context = "A puffed-up tail (piloerection) happens involuntarily when a cat is startled or frightened. The hair stands on end to make the cat look bigger. Often seen during the classic \"Halloween cat\" pose with an arched back. Give the cat space to calm down."
        ),
        CatBehavior(
            id = "loaf",
            name = "Loaf Position",
            emoji = "🍞",
            mood = "Relaxed",
            meaning = "Content, comfortable, slightly alert",
            context = "When a cat sits with all four paws tucked under their body (the \"loaf\"), they are comfortable and relaxed. Unlike full sleep positions, the loaf cat is still alert and ready to move. It's also a way to conserve body heat."
        ),
        CatBehavior(
            id = "gift_giving",
            name = "Bringing Gifts",
            emoji = "🎁",
            mood = "Loving",
            meaning = "Teaching you to hunt / bringing you presents out of love",
            context = "When cats bring you dead (or live!) prey, they are exhibiting the behavior of a mother teaching cubs to hunt, or sharing their bounty with their social group. It's a sign of love and trust. Discourage the behavior by playing more indoor hunting games and keeping cats indoors."
        ),
        CatBehavior(
            id = "midnight_zoomies",
            name = "Midnight Zoomies",
            emoji = "🏃",
            mood = "Energetic",
            meaning = "Natural energy burst at crepuscular hunting time",
            context = "Cats are naturally crepuscular (most active at dawn and dusk). Indoor cats may have this energy at 3am. Counter with active play sessions in the evening before bed to tire them out. A hungry cat is also more likely to wake you — try a small meal before bedtime."
        ),
        CatBehavior(
            id = "chattering",
            name = "Chattering at Prey",
            emoji = "🥸",
            mood = "Excited",
            meaning = "Hunting excitement / frustration",
            context = "The rapid jaw movement and chittering sound when watching birds is a fascinating behavior. Theories include: practice of the killing bite motion, extreme excitement, or even an attempt to lure prey with mimicked sounds. It's completely normal and a sign of a healthy hunting instinct."
        ),
        CatBehavior(
            id = "sitting_on_things",
            name = "Sitting On Your Things",
            emoji = "💻",
            mood = "Attention-seeking",
            meaning = "\"Pay attention to ME\" / scent marking your belongings",
            context = "When your cat sits on your laptop, book, or papers, they want your attention and are also marking your things with their scent. Your warmth and smell is also concentrated on your belongings. It's attention-seeking behavior mixed with bonding — they want to be where you are."
        ),
        CatBehavior(
            id = "hiding",
            name = "Hiding",
            emoji = "🙈",
            mood = "Stressed",
            meaning = "Overwhelmed, scared, needing private time",
            context = "Cats need safe spaces to retreat to when overwhelmed. Always provide hiding spots (cardboard boxes, covered beds). Sudden excessive hiding can indicate illness — if your cat is hiding more than usual and showing other symptoms, consult a vet. Never force a hiding cat out."
        ),
        CatBehavior(
            id = "grooming_you",
            name = "Grooming You",
            emoji = "🙏",
            mood = "Affectionate",
            meaning = "You are family — allogrooming (social grooming)",
            context = "Cats groom each other (allogrooming) to bond and show affection within their social group. When your cat licks your hair or skin, they're treating you as a fellow cat they care about. It's one of the highest compliments a cat can give!"
        ),
        CatBehavior(
            id = "tail_between_legs",
            name = "Tail Tucked Low",
            emoji = "😟",
            mood = "Anxious",
            meaning = "Submission, fear, anxiety",
            context = "A tail held low or tucked between the legs signals a fearful or anxious cat. Look for other body language clues: flattened ears, crouched body, dilated pupils. Find and eliminate the stressor if possible. Feliway diffusers and calming supplements can help chronically anxious cats."
        ),
        CatBehavior(
            id = "trilling",
            name = "Trilling",
            emoji = "🎵",
            mood = "Happy",
            meaning = "Happy greeting, positive acknowledgment",
            context = "A trill is a high-pitched, rolled sound — somewhere between a meow and a purr. Mother cats use it to call their kittens. Adult cats use it as a positive greeting to beloved humans. It means: \"Hey! I see you! I'm happy you're here!\""
        ),
        CatBehavior(
            id = "staring",
            name = "Prolonged Staring",
            emoji = "👇",
            mood = "Curious",
            meaning = "Assessment, curiosity, or challenge",
            context = "Context matters greatly. A relaxed stare with soft eyes = curiosity and comfort. A hard, unblinking stare with a stiff body = challenge or hunting mode. Between cats, prolonged eye contact is a dominance challenge. With humans, it's usually just intense curiosity or a request."
        ),
        CatBehavior(
            id = "nose_touch",
            name = "Nose Touch",
            emoji = "👃",
            mood = "Friendly",
            meaning = "Friendly greeting, \"I know you and like you\"",
            context = "Cats greet each other by touching noses — it's the feline equivalent of a handshake or hug. If your cat approaches and touches your nose or fingers with their nose, they're saying hello and accepting you as a friendly presence. Offer your finger at cat-nose level as an invitation."
        ),
        CatBehavior(
            id = "over_grooming",
            name = "Over-Grooming",
            emoji = "✂️",
            mood = "Stressed",
            meaning = "Anxiety, stress, or skin condition",
            context = "While grooming is normal, excessive grooming (psychogenic alopecia) that causes bald patches is not. It can indicate: stress or anxiety, skin allergies, fleas or parasites, or pain in the area being over-groomed. Consult a vet to rule out medical causes before addressing behavioral causes."
        ),
        CatBehavior(
            id = "sitting_in_box",
            name = "Sitting in Boxes/Circles",
            emoji = "📦",
            mood = "Curious",
            meaning = "Instinctive need for defined safe boundaries",
            context = "Cats are drawn to enclosed spaces because they provide security. Studies show cats will sit inside taped squares on the floor — even 2D \"boxes\"! Empty boxes become prime real estate immediately. This behavior is instinctive and relates to their need to have defined, secure territory."
        ),
        CatBehavior(
            id = "scraping_after_eating",
            name = "Pawing Around Food Bowl",
            emoji = "🐾",
            mood = "Instinctive",
            meaning = "Instinct to cache/hide food",
            context = "Scratching or \"caching\" motions around the food bowl mimic burying leftover prey in the wild. Cats try to cover uneaten food to hide it from scavengers or return to it later. It's harmless instinctive behavior, especially common if the cat isn't hungry or doesn't like the food."
        )
    )
}
