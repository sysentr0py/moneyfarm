package com.moneyfarm.ds.theme;

import androidx.compose.material.Typography;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmTypography.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0000¨\u0006\r"}, d2 = {"textStyle", "Landroidx/compose/ui/text/TextStyle;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "lineSpacingMultiplier", "", "textStyle-Rk4xWKU", "(Landroidx/compose/ui/text/font/FontFamily;JF)Landroidx/compose/ui/text/TextStyle;", "toMaterialTypography", "Landroidx/compose/material/Typography;", "Lcom/moneyfarm/ds/theme/MoneyfarmTypography;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MoneyfarmTypographyKt {
    /* renamed from: access$textStyle-Rk4xWKU */
    public static final /* synthetic */ TextStyle m12695access$textStyleRk4xWKU(FontFamily fontFamily, long j, float f) {
        return m12696textStyleRk4xWKU(fontFamily, j, f);
    }

    /* renamed from: textStyle-Rk4xWKU */
    public static final TextStyle m12696textStyleRk4xWKU(FontFamily fontFamily, long j, float f) {
        FontWeight normal = FontWeight.INSTANCE.getNormal();
        TextUnitKt.m9055checkArithmeticR2X_6o(j);
        return new TextStyle(0L, j, normal, (FontStyle) null, (FontSynthesis) null, fontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.pack(TextUnit.m9040getRawTypeimpl(j), TextUnit.m9042getValueimpl(j) * f), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null);
    }

    public static final Typography toMaterialTypography(MoneyfarmTypography moneyfarmTypography) {
        Intrinsics.checkNotNullParameter(moneyfarmTypography, "<this>");
        return new Typography(null, moneyfarmTypography.getH1(), moneyfarmTypography.getH2(), moneyfarmTypography.getH3(), moneyfarmTypography.getH4(), moneyfarmTypography.getH5(), moneyfarmTypography.getH6(), moneyfarmTypography.getLabel1(), moneyfarmTypography.getLabel2(), moneyfarmTypography.getBody1(), moneyfarmTypography.getBody2(), moneyfarmTypography.getLabel2(), moneyfarmTypography.getLabel2(), moneyfarmTypography.getLabel3(), 1, null);
    }
}
