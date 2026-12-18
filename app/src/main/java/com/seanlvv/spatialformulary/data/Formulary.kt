package com.seanlvv.spatialformulary.data

/**
 * A single formulary entry. Interaction text is written as short clinical prompts
 * rather than full monographs: the spatial card is meant to be a glance-and-go
 * reference, not a replacement for the hospital formulary.
 */
data class Drug(
    val name: String,
    val generic: String,
    val classLabel: String,
    val commonDose: String,
    val interactions: List<String>,
    val cautions: List<String>,
) {
    val interactionCount: Int get() = interactions.size
    val cautionCount: Int get() = cautions.size
}

object Formulary {

    fun findByGeneric(generic: String): Drug? =
        drugs.firstOrNull { it.generic.equals(generic.trim(), ignoreCase = true) }

    fun search(query: String): List<Drug> {
        val q = query.trim()
        if (q.isEmpty()) return drugs
        return drugs.filter { drug ->
            drug.name.contains(q, ignoreCase = true) ||
                drug.generic.contains(q, ignoreCase = true) ||
                drug.classLabel.contains(q, ignoreCase = true)
        }
    }

    val drugs: List<Drug> = listOf(
        Drug(
            name = "华法林",
            generic = "Warfarin",
            classLabel = "抗凝 · VKA",
            commonDose = "2.5–5 mg qd，按 INR 调整",
            interactions = listOf(
                "胺碘酮：抑制 CYP2C9，INR 明显升高，需减量并加密监测",
                "甲硝唑 / 复方磺胺：INR 升高风险高",
                "利福平：诱导代谢，抗凝作用减弱",
            ),
            cautions = listOf(
                "目标 INR 多为 2.0–3.0，机械瓣膜可更高",
                "含维生素 K 食物保持摄入稳定，而非完全忌口",
            ),
        ),
        Drug(
            name = "二甲双胍",
            generic = "Metformin",
            classLabel = "降糖 · 双胍类",
            commonDose = "500 mg bid 起始，随餐",
            interactions = listOf(
                "碘对比剂：检查前后需评估暂停，eGFR < 30 禁用",
                "酒精：增加乳酸酸中毒风险",
                "利尿剂 / NSAIDs：可能恶化肾功能",
            ),
            cautions = listOf(
                "eGFR < 30 禁用；30–45 不建议起始",
                "长期使用注意维生素 B12 缺乏",
            ),
        ),
        Drug(
            name = "阿托伐他汀",
            generic = "Atorvastatin",
            classLabel = "调脂 · 他汀",
            commonDose = "10–40 mg qn",
            interactions = listOf(
                "克拉霉素 / 伊曲康唑：CYP3A4 抑制，肌病风险升高",
                "葡萄柚汁：大量摄入可升高暴露",
                "吉非贝齐：肌病风险显著增加",
            ),
            cautions = listOf(
                "出现不明原因肌痛需查 CK",
                "活动性肝病禁用",
            ),
        ),
        Drug(
            name = "左氧氟沙星",
            generic = "Levofloxacin",
            classLabel = "抗菌 · 氟喹诺酮",
            commonDose = "500–750 mg qd",
            interactions = listOf(
                "含铝镁抗酸剂 / 铁剂：螯合吸收，需间隔 2 小时以上",
                "糖皮质激素：肌腱断裂风险增加",
                "胺碘酮：QT 延长叠加",
            ),
            cautions = listOf(
                "18 岁以下、妊娠期一般不作为首选",
                "重症肌无力患者慎用",
            ),
        ),
        Drug(
            name = "奥美拉唑",
            generic = "Omeprazole",
            classLabel = "抑酸 · PPI",
            commonDose = "20 mg qd，餐前",
            interactions = listOf(
                "氯吡格雷：抑制 CYP2C19 活化，可能降低抗血小板作用",
                "甲氨蝶呤高剂量：清除延迟",
                "地高辛：吸收可能增加",
            ),
            cautions = listOf(
                "长期使用关注低镁、骨折与肠道感染风险",
                "停药宜逐步减量，避免反跳性酸分泌",
            ),
        ),
        Drug(
            name = "布洛芬",
            generic = "Ibuprofen",
            classLabel = "镇痛 · NSAID",
            commonDose = "200–400 mg q6–8h prn",
            interactions = listOf(
                "ACEI/ARB + 利尿剂：三联用药增加急性肾损伤风险",
                "抗凝 / 抗血小板药：消化道出血风险叠加",
                "锂盐：血锂浓度升高",
            ),
            cautions = listOf(
                "消化性溃疡、严重心衰、CKD 慎用或禁用",
                "妊娠晚期禁用",
            ),
        ),
    )
}
