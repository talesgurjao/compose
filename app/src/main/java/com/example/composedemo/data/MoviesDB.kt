package com.example.composedemo.data

import com.example.composedemo.model.Genre
import com.example.composedemo.model.Movie

object MoviesDB {
	val movies = listOf(
		Movie(
			id = "1",
			title = "Echoes of Tomorrow",
			year = 2021,
			genre = Genre.SCI_FI,
			poster = "https://picsum.photos/300/450?random=1",
			summary = "A brilliant scientist discovers she can hear audio messages from her future self, forcing her to confront dangerous choices that could alter reality, relationships, and the fate of humanity itself.",
			cast = listOf("Emma Clarke", "Daniel Wright", "Sophia Nguyen", "Michael Harris", "Laura Bennett")
		),
		Movie(
			id = "2",
			title = "Crimson Harbor",
			year = 2019,
			genre = Genre.THRILLER,
			poster = "https://picsum.photos/300/450?random=2",
			summary = "When a hardened detective returns to his hometown, he uncovers a web of corruption, secrets, and murders hidden beneath the peaceful image of a quiet coastal harbor.",
			cast = listOf("Jack Monroe", "Olivia Stone", "Ethan Brooks", "Natalie Reed", "Thomas Avery")
		),
		Movie(
			id = "3",
			title = "Falling Skies",
			year = 2020,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=3",
			summary = "After surviving a tragic aviation disaster, two strangers struggle with guilt and grief while forming a fragile bond that helps them rediscover meaning, hope, and emotional healing.",
			cast = listOf("Lucas Turner", "Mia Collins", "Ryan Foster", "Emily Zhao", "Aaron Price")
		),
		Movie(
			id = "4",
			title = "Neon Streets",
			year = 2022,
			genre = Genre.ACTION,
			poster = "https://picsum.photos/300/450?random=4",
			summary = "In a sprawling futuristic city, an undercover police officer infiltrates a powerful crime syndicate while battling advanced technology, moral dilemmas, and enemies who know his true identity.",
			cast = listOf("Chris Dalton", "Vanessa Kim", "Andre Williams", "Sofia Morales", "Brian Scott")
		),
		Movie(
			id = "5",
			title = "The Last Orchard",
			year = 2018,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=5",
			summary = "As corporate developers threaten their ancestral farm, a fractured family reunites to protect their land, confront old wounds, and rediscover the legacy that binds them together.",
			cast = listOf("Henry Lawson", "Rachel Adams", "Peter O'Neill", "Clara Johansson", "Samuel Green")
		),
		Movie(
			id = "6",
			title = "Midnight Signal",
			year = 2023,
			genre = Genre.HORROR,
			poster = "https://picsum.photos/300/450?random=6",
			summary = "A late night radio host begins receiving disturbing calls from voices claiming to be dead, slowly realizing the broadcasts may be opening a doorway to something truly evil.",
			cast = listOf("Liam Parker", "Isabella Cruz", "Noah Mitchell", "Hannah Lee", "Victor Ramos")
		),
		Movie(
			id = "7",
			title = "Golden Horizon",
			year = 2017,
			genre = Genre.ADVENTURE,
			poster = "https://picsum.photos/300/450?random=7",
			summary = "A daring group of explorers embark on a perilous desert expedition to uncover a legendary lost city, facing betrayal, extreme conditions, and ancient mysteries along the way.",
			cast = listOf("Oliver Grant", "Ava Robinson", "Marcus Hill", "Nina Patel", "George Coleman")
		),
		Movie(
			id = "8",
			title = "Paper Hearts",
			year = 2020,
			genre = Genre.ROMANCE,
			poster = "https://picsum.photos/300/450?random=8",
			summary = "Two lonely writers begin exchanging anonymous letters, slowly falling in love through words alone, unaware that fate keeps pushing them closer together in everyday life.",
			cast = listOf("Ella Thompson", "Benjamin Fox", "Lucy Martin", "David Chen", "Rebecca Hall")
		),
		Movie(
			id = "9",
			title = "Iron Divide",
			year = 2021,
			genre = Genre.WAR,
			poster = "https://picsum.photos/300/450?random=9",
			summary = "On opposite sides of a brutal war, soldiers struggle to survive impossible conditions, questioning loyalty, humanity, and the true cost of conflict amid relentless violence.",
			cast = listOf("Andrew Miller", "Jonas Richter", "Paul Kowalski", "Yuki Tanaka", "Carlos Mendes")
		),
		Movie(
			id = "10",
			title = "Static Noise",
			year = 2019,
			genre = Genre.MYSTERY,
			poster = "https://picsum.photos/300/450?random=10",
			summary = "A skeptical journalist investigates a remote town plagued by unexplained electronic failures, uncovering a hidden experiment that threatens both residents and the outside world.",
			cast = listOf("Kate Sullivan", "Mark Reynolds", "Julia Park", "Steven Moore", "Linda Cooper")
		),
		Movie(
			id = "11",
			title = "Solar Drift",
			year = 2024,
			genre = Genre.SCI_FI,
			poster = "https://picsum.photos/300/450?random=11",
			summary = "After their spacecraft is pulled off course, a stranded crew must survive dwindling resources, isolation, and rising tensions while searching desperately for a way back home.",
			cast = listOf("Nathan Brooks", "Zoe Alvarez", "Ian McCarthy", "Priya Desai", "Cole Anderson")
		),
		Movie(
			id = "12",
			title = "Beneath the Ice",
			year = 2018,
			genre = Genre.THRILLER,
			poster = "https://picsum.photos/300/450?random=12",
			summary = "An Antarctic research team uncovers a mysterious structure buried beneath the ice, awakening an ancient threat that tests their sanity, trust, and will to survive.",
			cast = listOf("Eric Johansson", "Monica Ruiz", "Tom Bennett", "Elena Petrova", "Will Carter")
		),
		Movie(
			id = "13",
			title = "City of Strings",
			year = 2022,
			genre = Genre.MUSIC,
			poster = "https://picsum.photos/300/450?random=13",
			summary = "A gifted violinist moves to a harsh metropolitan city, struggling with rejection and self doubt while chasing artistic success and learning the true cost of ambition.",
			cast = listOf("Anna Weber", "Julian Ross", "Maya Singh", "Leo Hoffman", "Claire Dupont")
		),
		Movie(
			id = "14",
			title = "Run Silent",
			year = 2021,
			genre = Genre.ACTION,
			poster = "https://picsum.photos/300/450?random=14",
			summary = "A former assassin living in hiding is forced back into violence to protect the only person he spared, triggering a relentless chase across international borders.",
			cast = listOf("Dylan Cross", "Marina Volkov", "Sean O'Brien", "Fatima Noor", "Kevin Blake")
		),
		Movie(
			id = "15",
			title = "Wild Ember",
			year = 2016,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=15",
			summary = "After a devastating wildfire, a veteran firefighter confronts survivor’s guilt, strained family ties, and the emotional scars left behind by years of dangerous service.",
			cast = listOf("Patrick Lewis", "Joanna King", "Robert Fields", "Samantha Lowe", "Chris Nolan")
		),
		Movie(
			id = "16",
			title = "Lunar Market",
			year = 2023,
			genre = Genre.COMEDY,
			poster = "https://picsum.photos/300/450?random=16",
			summary = "On the moon’s first permanent colony, a group of eccentric settlers open an interstellar flea market, leading to absurd conflicts, friendships, and unexpected success.",
			cast = listOf("Elliot Barnes", "Tara Wilson", "Mo Ahmed", "Sophie Laurent", "Ben Torres")
		),
		Movie(
			id = "17",
			title = "The Quiet Flood",
			year = 2020,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=17",
			summary = "When an unpredicted flood devastates their town, residents must rebuild their homes and relationships while confronting buried secrets and unresolved personal conflicts.",
			cast = listOf("James Holloway", "Irene Novak", "Lucas Moretti", "Alicia Brown", "Owen Fisher")
		),
		Movie(
			id = "18",
			title = "Phantom Circuit",
			year = 2022,
			genre = Genre.CYBERPUNK,
			poster = "https://picsum.photos/300/450?random=18",
			summary = "In a neon drenched future, a skilled hacker investigates a digital ghost haunting global networks, uncovering a conspiracy linking artificial intelligence and lost human consciousness.",
			cast = listOf("Alexei Morozov", "Jamie Lin", "Connor Price", "Valeria Soto", "Matt Jenkins")
		),
		Movie(
			id = "19",
			title = "Northbound",
			year = 2017,
			genre = Genre.ADVENTURE,
			poster = "https://picsum.photos/300/450?random=19",
			summary = "A group of friends trek across unforgiving frozen wilderness, battling nature, dwindling supplies, and personal fears while searching for a rumored safe haven.",
			cast = listOf("Trevor Young", "Elisa Romano", "Paul Sinclair", "Nora Feldman", "Hugo Silva")
		),
		Movie(
			id = "20",
			title = "Velvet Lies",
			year = 2019,
			genre = Genre.CRIME,
			poster = "https://picsum.photos/300/450?random=20",
			summary = "A charismatic nightclub owner becomes entangled with organized crime, forcing him to balance loyalty, deception, and survival as the criminal underworld closes in.",
			cast = listOf("Victor Lane", "Bianca Russo", "Frank Donovan", "Leah Cohen", "Miles Turner")
		),
		Movie(
			id = "21",
			title = "Ashes & Snow",
			year = 2024,
			genre = Genre.ROMANCE,
			poster = "https://picsum.photos/300/450?random=21",
			summary = "In a competitive winter sports town, two bitter rivals discover unexpected love while training for championships, challenging long held grudges and personal ambitions.",
			cast = listOf("Caleb Morgan", "Freya Lindholm", "Jason Wu", "Emily Frost", "Tomás Vega")
		),
		Movie(
			id = "22",
			title = "Deep Current",
			year = 2018,
			genre = Genre.THRILLER,
			poster = "https://picsum.photos/300/450?random=22",
			summary = "A professional diving team searching for sunken treasure encounters a terrifying secret beneath the ocean, turning their mission into a desperate fight for survival.",
			cast = listOf("Scott Palmer", "Anya Kuznetsova", "Miguel Rios", "Bethany Shore", "Luke Dawson")
		),
		Movie(
			id = "23",
			title = "Clockwork Faith",
			year = 2021,
			genre = Genre.FANTASY,
			poster = "https://picsum.photos/300/450?random=23",
			summary = "In a city powered entirely by magical machinery, a young engineer uncovers a failing core and must choose between preserving tradition or saving countless lives.",
			cast = listOf("Eleanor Finch", "Rowan Black", "Theo Summers", "Isla Monroe", "Victor Hale")
		),
		Movie(
			id = "24",
			title = "After the Parade",
			year = 2016,
			genre = Genre.INDIE,
			poster = "https://picsum.photos/300/450?random=24",
			summary = "Following graduation, a group of friends drift apart while navigating careers, relationships, and identity, slowly realizing adulthood rarely follows their expectations.",
			cast = listOf("Megan Pierce", "Jordan Ellis", "Sam Patel", "Lily Nguyen", "Chris Walker")
		),
		Movie(
			id = "25",
			title = "Redline Mercy",
			year = 2022,
			genre = Genre.ACTION,
			poster = "https://picsum.photos/300/450?random=25",
			summary = "A fearless street racer is forced into the criminal underworld to save his sister, leading to explosive chases, betrayal, and a final high speed showdown.",
			cast = listOf("Tony Alvarez", "Kara Miles", "Dmitri Volkov", "Shawn Lee", "Rosa Martinez")
		),
		Movie(
			id = "26",
			title = "Glass Island",
			year = 2020,
			genre = Genre.MYSTERY,
			poster = "https://picsum.photos/300/450?random=26",
			summary = "Guests invited to an exclusive island retreat begin vanishing one by one, forcing the survivors to uncover the truth before they become the next victims.",
			cast = listOf("Victoria Shaw", "Alan Pierce", "Monique Laurent", "Evan Cole", "Sarah Kim")
		),
		Movie(
			id = "27",
			title = "Second Sunrise",
			year = 2023,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=27",
			summary = "After a prolonged global blackout, neighbors in a small city rediscover community, resilience, and hope while rebuilding their lives from complete darkness.",
			cast = listOf("Daniel Cho", "Ruth Meyers", "Felix Grant", "Paola Conti", "Ben Howard")
		),
		Movie(
			id = "28",
			title = "The Hollow King",
			year = 2019,
			genre = Genre.FANTASY,
			poster = "https://picsum.photos/300/450?random=28",
			summary = "A reluctant hero rises to challenge a cursed ruler draining life from the kingdom, embarking on a dangerous quest filled with magic, sacrifice, and destiny.",
			cast = listOf("Arthur Bell", "Lena Frost", "Marcus Dawn", "Helena Voss", "Simon Drake")
		),
		Movie(
			id = "29",
			title = "Final Frequency",
			year = 2021,
			genre = Genre.SCI_FI,
			poster = "https://picsum.photos/300/450?random=29",
			summary = "As Earth prepares its final broadcast to deep space, a scientist uncovers a signal that may prove humanity is not alone and never has been.",
			cast = listOf("Rachel Bloom", "Isaac Turner", "Omar Khalid", "Jenny Park", "Colin Reeves")
		),
		Movie(
			id = "30",
			title = "Sunset Over Pine Lake",
			year = 2015,
			genre = Genre.DRAMA,
			poster = "https://picsum.photos/300/450?random=30",
			summary = "Decades after a shared tragedy, old friends reunite at a lakeside town, reflecting on love, regret, and the memories that shaped their lives.",
			cast = listOf("Margaret Hill", "John Whitaker", "Ellen Brooks", "Frank Lewis", "Diane Porter")
		)
	)

}