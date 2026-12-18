package com.seanlvv.spatialformulary.content

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.foundation.content.SpatialView
import com.seanlvv.spatialformulary.data.Drug
import com.seanlvv.spatialformulary.data.Formulary

private val CardIdle = Color(0xFF1B2430)
private val CardSelected = Color(0xFF2C6DF2)
private val Panel = Color(0xFF121820)
private val Body = Color(0xFFD6DEE8)
private val Muted = Color(0xFF8E9BAA)
private val Warn = Color(0xFFFFC24B)

@Composable
fun HomeVolume() {
    var selected by remember { mutableStateOf(Formulary.drugs.first()) }

    Row(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Column(modifier = Modifier.width(420.dp)) {
            Text(text = "空间用药速查", fontSize = 28.sp, color = Color.White)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "选一张卡片，下方显示相互作用与注意点。数据仅作学习速查，不替代医院处方集。",
                fontSize = 13.sp,
                color = Muted,
            )
            Spacer(modifier = Modifier.height(18.dp))

            Formulary.drugs.chunked(2).forEach { row ->
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                    row.forEach { drug ->
                        DrugCard(
                            drug = drug,
                            active = drug.generic == selected.generic,
                            modifier = Modifier.width(198.dp).padding(end = 10.dp),
                        ) { selected = drug }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(24.dp))

        Column(modifier = Modifier.fillMaxSize()) {
            MoleculeCluster(active = selected)
            Spacer(modifier = Modifier.height(16.dp))
            DetailPanel(selected)
        }
    }
}

@Composable
private fun DrugCard(drug: Drug, active: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (active) CardSelected else CardIdle)
            .clickable(onClick = onClick)
            .padding(14.dp),
    ) {
        Text(text = drug.name, fontSize = 18.sp, color = Color.White)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = drug.generic, fontSize = 12.sp, color = if (active) Color(0xFFDCE7FF) else Muted)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = drug.classLabel, fontSize = 12.sp, color = if (active) Color.White else Body)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "相互作用 ${drug.interactionCount} 条 · 注意点 ${drug.cautionCount} 条",
            fontSize = 11.sp,
            color = if (active) Color(0xFFB8CCFF) else Muted,
        )
    }
}

@Composable
private fun DetailPanel(drug: Drug) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
            .background(Panel)
            .padding(18.dp),
    ) {
        Row {
            Text(text = drug.name, fontSize = 20.sp, color = Color.White)
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = drug.generic, fontSize = 13.sp, color = Muted)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "${drug.interactionCount} 条相互作用 · ${drug.cautionCount} 条注意点",
                fontSize = 12.sp,
                color = Warn,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "常用剂量　" + drug.commonDose, fontSize = 13.sp, color = Body)
        Spacer(modifier = Modifier.height(14.dp))

        Text(text = "相互作用", fontSize = 14.sp, color = Warn)
        Spacer(modifier = Modifier.height(6.dp))
        drug.interactions.forEach { line ->
            Text(text = "· " + line, fontSize = 13.sp, color = Body, modifier = Modifier.padding(bottom = 6.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "注意点", fontSize = 14.sp, color = Warn)
        Spacer(modifier = Modifier.height(6.dp))
        drug.cautions.forEach { line ->
            Text(text = "· " + line, fontSize = 13.sp, color = Body, modifier = Modifier.padding(bottom = 6.dp))
        }
    }
}

/**
 * Placeholder 3D anchor for the currently selected drug. The template ships box.usdz;
 * swap the asset URL for a per-drug USD model as those get authored.
 */
@Composable
private fun MoleculeCluster(active: Drug) {
    Box(modifier = Modifier.height(220.dp).fillMaxWidth()) {
        SpatialView(initial = { content, _ ->
            val model = Entity.loadSuspend("asset://box.usdz")
            content.addEntity(model)
        })
        Text(
            text = "3D 锚点　" + active.generic,
            fontSize = 12.sp,
            color = Muted,
            modifier = Modifier.padding(8.dp),
        )
    }
}
