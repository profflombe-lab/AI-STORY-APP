package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

internal val bulkAllPartners = listOf(
    Partner.ANYONE, Partner.BOYFRIEND, Partner.GIRLFRIEND, Partner.HUSBAND, Partner.WIFE,
    Partner.BEST_FRIEND, Partner.MALE_FRIEND, Partner.FEMALE_FRIEND, Partner.NEW_FRIEND,
    Partner.FAMILY, Partner.GROUP
)

internal val bulkRomanticPartners = listOf(
    Partner.BOYFRIEND, Partner.GIRLFRIEND, Partner.HUSBAND, Partner.WIFE, Partner.ANYONE
)

internal val bulkFriendPartners = listOf(
    Partner.BEST_FRIEND, Partner.MALE_FRIEND, Partner.FEMALE_FRIEND, Partner.NEW_FRIEND,
    Partner.GROUP, Partner.ANYONE
)

internal val bulkAdultPartners = listOf(
    Partner.BOYFRIEND, Partner.GIRLFRIEND, Partner.HUSBAND, Partner.WIFE, Partner.BEST_FRIEND, Partner.GROUP
)

internal fun bq(
    id: String,
    categoryId: String,
    sub: String,
    topic: String,
    mood: Mood,
    type: QuestionType,
    depth: DepthLevel,
    partners: List<Partner>,
    text: String,
    followUp: String
): QuestionItem = QuestionItem(
    id = id,
    text = text,
    followUp = followUp,
    categoryId = categoryId,
    subCategoryId = sub,
    topic = topic,
    mood = mood,
    type = type,
    depth = depth,
    partners = partners,
    tags = listOf(categoryId, sub),
    popularity = 70 + (id.hashCode().let { if (it < 0) -it else it } % 28),
    isNew = true
)
