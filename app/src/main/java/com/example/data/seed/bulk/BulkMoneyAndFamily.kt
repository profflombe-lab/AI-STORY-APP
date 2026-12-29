package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object BulkMoneyAndFamily {
    private fun m(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "money_career", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    private fun f(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "family_society", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    val moneyQuestions: List<QuestionItem> = listOf(
        m("bm_01", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Are you a natural saver, a spontaneous spender, or a stress shopper?", "What purchase gives it away immediately?"),
        m("bm_02", "finances", "Money", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What is the most ridiculous thing you wasted money on with zero regrets?", "Would you buy it again?"),
        m("bm_03", "finances", "Money", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.MEDIUM, "What money habit did you copy straight from watching your parents?", "Did it help or trap you?"),
        m("bm_04", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How much savings makes you finally exhale and sleep peacefully?", "Does that number keep moving up?"),
        m("bm_05", "finances", "Money", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Does money actually buy happiness—or just remove the misery of stress?", "Where does extra money stop helping?"),
        m("bm_06", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Would you tell your partner your exact salary, savings, and debt on day one of living together?", "What scares people about sharing numbers?"),
        m("bm_07", "finances", "Money", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What tiny recurring subscription do you keep paying for without using?", "Why is canceling weirdly hard?"),
        m("bm_08", "finances", "Money", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What is the difference between looking rich and actually being free?", "Who fools themselves most?"),
        m("bm_09", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If your income doubled tomorrow, what one thing stays exactly the same?", "And what changes first?"),
        m("bm_10", "finances", "Money", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "When did you feel richest in life even if your account was tiny?", "What made it feel abundant?"),
        m("bm_11", "finances", "Money", Mood.CONTROVERSIAL, QuestionType.DECISION, DepthLevel.MEDIUM, "Should friends split bills evenly or only pay for what they actually ordered?", "When does tracking pennies ruin a hangout?"),
        m("bm_12", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What is one luxury that is 100% worth every cent to you?", "And one luxury you think is pure scam?"),
        m("bm_13", "debt", "Debt", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "Have you ever avoided checking your bank balance because you already knew it would hurt?", "What helped you face the numbers?"),
        m("bm_14", "debt", "Debt", Mood.DIRECT, QuestionType.BELIEF, DepthLevel.MEDIUM, "What kind of debt feels smart—and what kind is just chaining your future self?", "Where did you learn that lesson?"),
        m("bm_15", "debt", "Debt", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "Have you ever lent money to family or a friend and never got a dime back?", "Did it ruin the relationship?"),
        m("bm_16", "debt", "Debt", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "What was your toughest broke season—and what creative trick kept you going?", "How did it shape your spending today?"),
        m("bm_17", "debt", "Debt", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If a friend begs to co-sign a loan, is it an instant no?", "How do you refuse without guilt?"),
        m("bm_18", "debt", "Debt", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Why do people borrow money to impress people they don't even like?", "Have you ever felt that pressure?"),
        m("bm_19", "debt", "Debt", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.MEDIUM, "What financial mistake took you longest to recover from?", "What rule protects you now?"),
        m("bm_20", "debt", "Debt", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If you lost your job tomorrow, how many months could you stay afloat?", "What plan B matters most?"),
        m("bm_21", "debt", "Debt", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "How does money stress change your mood toward people you love?", "Do you hide it or share it?"),
        m("bm_22", "debt", "Debt", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What's the smartest money move you made before turning thirty?", "Or the one you wish you made?"),
        m("bm_23", "business", "Business", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Would you ever start a business with your best friend—or does that ruin both?", "What contract keeps peace?"),
        m("bm_24", "business", "Business", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If you had $5,000 and one weekend to make profit legally, what would you sell?", "Who is your first buyer?"),
        m("bm_25", "business", "Business", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.MEDIUM, "What is one mistake new bosses make that immediately loses great workers?", "Have you lived under a boss like that?"),
        m("bm_26", "business", "Business", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What separates a real entrepreneur from someone who just loves talking about ideas?", "Which trap catches you?"),
        m("bm_27", "business", "Business", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What everyday annoying problem deserves a better business right now?", "Would you actually pay for the fix?"),
        m("bm_28", "business", "Business", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "In business, is it better to be liked by everyone or slightly feared for high standards?", "Can you earn respect without fear?"),
        m("bm_29", "business", "Business", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What side hustle or dream business stays in your notes app?", "What stops you from testing it tiny?"),
        m("bm_30", "business", "Business", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How do you price your skill fairly without feeling guilty or begging?", "What taught you your worth?"),
        m("bm_31", "business", "Business", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "What is the biggest lie hustle culture sells young people?", "What actually builds wealth slowly?"),
        m("bm_32", "business", "Business", Mood.INTELLECTUAL, QuestionType.DECISION, DepthLevel.MEDIUM, "Would you rather own 100% of a small business or 10% of a giant one?", "Which gives more freedom?"),
        m("bm_33", "work_life", "Work", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Would you stay at a toxic job for double pay—for how long?", "What is your walk-away price?"),
        m("bm_34", "work_life", "Work", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What part of your job secretly drains you more than the hard tasks?", "Pointless meetings?"),
        m("bm_35", "work_life", "Work", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you live to work or strictly work to live?", "Has that balance shifted?"),
        m("bm_36", "work_life", "Work", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If your coworkers described your working style in three honest words, what would they say?", "Fair or brutal?"),
        m("bm_37", "work_life", "Work", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What's the most awkward office or workplace fail you ever watched happen?", "Did everyone pretend not to see?"),
        m("bm_38", "work_life", "Work", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Who was the best mentor or manager you ever had—what did they do differently?", "Do you pass that forward?"),
        m("bm_39", "work_life", "Work", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is remote work actually better for life, or quietly ruining teamwork?", "Which fits your brain best?"),
        m("bm_40", "work_life", "Work", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What makes you instantly lose respect for a manager?", "How do you handle them without blowing up?"),
        m("bm_41", "work_life", "Work", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "If you retired next Monday, how would you spend month three after boredom hits?", "What gives your days real meaning?"),
        m("bm_42", "work_life", "Work", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever stayed in a safe job way past the day you stopped growing?", "What pulled you out—or kept you there?"),
        m("bm_43", "finances", "Money", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should the person who earns more pay a bigger share of bills?", "How do couples keep respect equal?"),
        m("bm_44", "business", "Business", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What skill pays wildly well today that schools never taught you?", "How did you discover it?"),
        m("bm_45", "work_life", "Work", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What career did you dream of as a kid—and would you still try it for one day?", "What sounded cool about it?"),
        m("bm_46", "finances", "Money", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What does 'enough' look like for you so you stop moving the finish line?", "Do you think you'll ever feel done?")
    )

    val familyQuestions: List<QuestionItem> = listOf(
        f("bfa_01", "family_conflicts", "Family", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "What unspoken rule runs your family even though nobody admits it?", "Who gets punished for breaking it?"),
        f("bfa_02", "family_conflicts", "Family", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "Is 'but they're family' ever a good enough excuse to accept bad treatment?", "Where do you draw the line?"),
        f("bfa_03", "family_conflicts", "Family", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Which family dinner topic instantly starts a mini war?", "Who usually throws the first match?"),
        f("bfa_04", "family_conflicts", "Family", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "How do you heal when a parent can't apologize the way you need?", "Do you lower expectations or step back?"),
        f("bfa_05", "family_conflicts", "Family", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What role were you stuck playing in your family—peacemaker, rebel, helper, or achiever?", "Did you ever get to drop it?"),
        f("bfa_06", "family_conflicts", "Family", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "When in-laws interfere in a relationship, whose job is it to shut it down?", "What happens when your partner won't?"),
        f("bfa_07", "family_conflicts", "Family", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What classic guilt-trip line do parents everywhere secretly share?", "Does it still work on you?"),
        f("bfa_08", "family_conflicts", "Family", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What cycle from your family tree ends strictly with you?", "What new habit replaces it?"),
        f("bfa_09", "family_conflicts", "Family", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Which sibling got away with murder while everyone watched you like a hawk?", "Is it still funny or still annoying?"),
        f("bfa_10", "family_conflicts", "Family", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "How should adult children balance caring for aging parents and protecting their own families?", "What honest talk should happen early?"),
        f("bfa_11", "family_conflicts", "Family", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "When did you first realize your parents were just imperfect humans figuring life out?", "Did it make you softer toward them?"),
        f("bfa_12", "family_conflicts", "Family", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Are you actually close with your relatives, or mostly close because of shared last names?", "Who would you pick as a friend anyway?"),
        f("bfa_13", "parenting", "Parenting", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should kids be pushed hard to excel, or protected so they enjoy childhood freely?", "Where is the healthy sweet spot?"),
        f("bfa_14", "parenting", "Parenting", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What parenting rule from your own childhood would you throw in the trash?", "And which old-school rule still works?"),
        f("bfa_15", "parenting", "Parenting", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.MEDIUM, "At what age should a kid get their own smartphone and social media?", "How would you guard their attention?"),
        f("bfa_16", "parenting", "Parenting", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What matters more for a child: feeling deeply heard or strictly guided?", "What breaks if one is missing?"),
        f("bfa_17", "parenting", "Parenting", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should parents pay kids for chores, or should helping home be unpaid duty?", "What does each method teach?"),
        f("bfa_18", "parenting", "Parenting", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If you become a parent—or are one—what mistake scares you most?", "How do you apologize to a kid?"),
        f("bfa_19", "parenting", "Parenting", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should parents share money struggles openly with kids or shield them completely?", "What age changes the answer?"),
        f("bfa_20", "parenting", "Parenting", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "What simple thing do you wish your parents said to you more often growing up?", "Do you say it to kids around you?"),
        f("bfa_21", "parenting", "Parenting", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is it wise to track your teenager's phone location, or does it wreck trust?", "When does safety beat privacy?"),
        f("bfa_22", "parenting", "Parenting", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Should adult kids have to follow house rules when living rent-free at home?", "What makes it feel fair for both sides?"),
        f("bfa_23", "parenting", "Parenting", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What's the funniest kid logic you ever heard someone defend seriously?", "Did you have to hold back laughter?"),
        f("bfa_24", "parenting", "Parenting", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How do you raise confident kids without accidentally raising entitled ones?", "What weekly habit builds grit?"),
        f("bfa_25", "culture", "Culture", Mood.CONTROVERSIAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What tradition from your culture should survive forever—and which one needs to retire?", "Why does changing tradition trigger people?"),
        f("bfa_26", "culture", "Culture", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Does modern life give us too much freedom and too little belonging?", "What did older generations have right?"),
        f("bfa_27", "culture", "Culture", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Why do people judge younger generations harshly the second they get older?", "What's already annoying you about teens?"),
        f("bfa_28", "culture", "Culture", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.MEDIUM, "Should respect for elders be automatic, or earned through character too?", "How do you honor age without tolerating abuse?"),
        f("bfa_29", "culture", "Culture", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Do weddings today cost way too much for one day of photos?", "What would your honest budget be?"),
        f("bfa_30", "culture", "Culture", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What expectation placed on men or women in society is completely outdated?", "And which old standard still helps?"),
        f("bfa_31", "culture", "Culture", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What holiday or family ritual feels like pure magic to you?", "Who keeps it alive?"),
        f("bfa_32", "culture", "Culture", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What value would vanish if neighbors completely stopped looking out for one another?", "How do you rebuild village trust?"),
        f("bfa_33", "culture", "Culture", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Does society reward loudness over actual kindness right now?", "Who proves quiet strength still wins?"),
        f("bfa_34", "culture", "Culture", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If aliens studied your city for one week, what weird habit would confuse them most?", "How would you explain it?"),
        f("bfa_35", "moral_dilemmas", "Morals", Mood.CHALLENGING, QuestionType.DECISION, DepthLevel.DEEP, "If you found a wallet stuffed with cash and no ID, do you turn it in or keep it?", "Does the amount change your honesty?"),
        f("bfa_36", "moral_dilemmas", "Morals", Mood.CHALLENGING, QuestionType.DECISION, DepthLevel.DEEP, "Would you expose your own brother if he committed a serious crime—or help him hide?", "Where does family stop?"),
        f("bfa_37", "moral_dilemmas", "Morals", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is it ever right to break an unfair law on purpose?", "Give one real example."),
        f("bfa_38", "moral_dilemmas", "Morals", Mood.CHALLENGING, QuestionType.DECISION, DepthLevel.DEEP, "If a cashier gives you extra change by mistake, do you always give it back?", "Even at a giant rich supermarket?"),
        f("bfa_39", "moral_dilemmas", "Morals", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "Should good people still get punished for awful mistakes they made fifteen years ago?", "When does second-chance grace apply?"),
        f("bfa_40", "moral_dilemmas", "Morals", Mood.CHALLENGING, QuestionType.DECISION, DepthLevel.DEEP, "If telling a lie saves someone's life, is it still morally wrong?", "Where do absolute rules bend?"),
        f("bfa_41", "moral_dilemmas", "Morals", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Do people actually care about justice, or mostly about punishing the side they hate?", "How do you stay fair?"),
        f("bfa_42", "moral_dilemmas", "Morals", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Would you take a million dollars if a total stranger lost their savings unfairly?", "Why or why not?"),
        f("bfa_43", "family_conflicts", "Family", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Who in your family understands the real you best—not the polished version?", "How do you protect that bond?"),
        f("bfa_44", "parenting", "Parenting", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What simple life skill should every kid master before leaving home at eighteen?", "Cooking, budgeting, or handling rejection?"),
        f("bfa_45", "culture", "Culture", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What's the funniest cultural misunderstanding you've ever seen or caused?", "Did everyone laugh once it clicked?"),
        f("bfa_46", "moral_dilemmas", "Morals", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "If nobody on earth would ever find out, what tempted rule would still stop you?", "Is that conscience or fear?")
    )
}
