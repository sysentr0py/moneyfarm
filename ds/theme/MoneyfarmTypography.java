package com.moneyfarm.ds.theme;

import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmTypography.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013B\u009f\u0001\b\u0016\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006("}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmTypography;", "", "h1", "Landroidx/compose/ui/text/TextStyle;", "h2", "h3", "h4", "h5", "h6", "number1", "body1", "body2", "label1", "label2", "label3", "footer1", "button", "buttonSmall", "<init>", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "semiBold", "Landroidx/compose/ui/text/font/FontFamily;", "regular", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "getH1", "()Landroidx/compose/ui/text/TextStyle;", "getH2", "getH3", "getH4", "getH5", "getH6", "getNumber1", "getBody1", "getBody2", "getLabel1", "getLabel2", "getLabel3", "getFooter1", "getButton", "getButtonSmall", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MoneyfarmTypography {
    public static final int $stable = 0;
    private final TextStyle body1;
    private final TextStyle body2;
    private final TextStyle button;
    private final TextStyle buttonSmall;
    private final TextStyle footer1;
    private final TextStyle h1;
    private final TextStyle h2;
    private final TextStyle h3;
    private final TextStyle h4;
    private final TextStyle h5;
    private final TextStyle h6;
    private final TextStyle label1;
    private final TextStyle label2;
    private final TextStyle label3;
    private final TextStyle number1;

    private MoneyfarmTypography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15) {
        this.h1 = textStyle;
        this.h2 = textStyle2;
        this.h3 = textStyle3;
        this.h4 = textStyle4;
        this.h5 = textStyle5;
        this.h6 = textStyle6;
        this.number1 = textStyle7;
        this.body1 = textStyle8;
        this.body2 = textStyle9;
        this.label1 = textStyle10;
        this.label2 = textStyle11;
        this.label3 = textStyle12;
        this.footer1 = textStyle13;
        this.button = textStyle14;
        this.buttonSmall = textStyle15;
    }

    public final TextStyle getH1() {
        return this.h1;
    }

    public final TextStyle getH2() {
        return this.h2;
    }

    public final TextStyle getH3() {
        return this.h3;
    }

    public final TextStyle getH4() {
        return this.h4;
    }

    public final TextStyle getH5() {
        return this.h5;
    }

    public final TextStyle getH6() {
        return this.h6;
    }

    public final TextStyle getNumber1() {
        return this.number1;
    }

    public final TextStyle getBody1() {
        return this.body1;
    }

    public final TextStyle getBody2() {
        return this.body2;
    }

    public final TextStyle getLabel1() {
        return this.label1;
    }

    public final TextStyle getLabel2() {
        return this.label2;
    }

    public final TextStyle getLabel3() {
        return this.label3;
    }

    public final TextStyle getFooter1() {
        return this.footer1;
    }

    public final TextStyle getButton() {
        return this.button;
    }

    public final TextStyle getButtonSmall() {
        return this.buttonSmall;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MoneyfarmTypography(FontFamily fontFamily, FontFamily fontFamily2, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(r1, r2, r18, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r3, (i & 16384) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(r2, Dimens.FontSize.INSTANCE.m12319getFooter1XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getFooter1()) : textStyle13);
        TextStyle textStyle14;
        TextStyle textStyle15;
        FontFamily FontFamily = (i & 1) != 0 ? FontFamilyKt.FontFamily(FontKt.m8376FontYpTlLL0$default(R.font.font_family_inter_semibold, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null)) : fontFamily;
        FontFamily FontFamily2 = (i & 2) != 0 ? FontFamilyKt.FontFamily(FontKt.m8376FontYpTlLL0$default(R.font.font_family_inter_regular, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null)) : fontFamily2;
        TextStyle m12695access$textStyleRk4xWKU = (i & 4) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12320getH1XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH1()) : textStyle;
        TextStyle m12695access$textStyleRk4xWKU2 = (i & 8) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12321getH2XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH2()) : textStyle2;
        TextStyle m12695access$textStyleRk4xWKU3 = (i & 16) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12322getH3XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH3()) : textStyle3;
        TextStyle m12695access$textStyleRk4xWKU4 = (i & 32) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12323getH4XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH4()) : textStyle4;
        TextStyle m12695access$textStyleRk4xWKU5 = (i & 64) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12324getH5XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH5()) : textStyle5;
        TextStyle m12695access$textStyleRk4xWKU6 = (i & 128) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12325getH6XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getH6()) : textStyle6;
        TextStyle m12695access$textStyleRk4xWKU7 = (i & 256) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily2, Dimens.FontSize.INSTANCE.m12329getNumber1XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getNumber1()) : textStyle7;
        TextStyle m12695access$textStyleRk4xWKU8 = (i & 512) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily2, Dimens.FontSize.INSTANCE.m12317getBody1XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getBody1()) : textStyle8;
        TextStyle m12695access$textStyleRk4xWKU9 = (i & 1024) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily2, Dimens.FontSize.INSTANCE.m12318getBody2XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getBody2()) : textStyle9;
        TextStyle m12695access$textStyleRk4xWKU10 = (i & 2048) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily2, Dimens.FontSize.INSTANCE.m12326getLabel1XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getLabel1()) : textStyle10;
        TextStyle m12695access$textStyleRk4xWKU11 = (i & 4096) != 0 ? MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12327getLabel2XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getLabel2()) : textStyle11;
        if ((i & 8192) != 0) {
            textStyle14 = m12695access$textStyleRk4xWKU;
            textStyle15 = MoneyfarmTypographyKt.m12695access$textStyleRk4xWKU(FontFamily, Dimens.FontSize.INSTANCE.m12328getLabel3XSAIIZE(), Dimens.LineSpacingMultiplier.INSTANCE.getLabel3());
        } else {
            textStyle14 = m12695access$textStyleRk4xWKU;
            textStyle15 = textStyle12;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoneyfarmTypography(FontFamily semiBold, FontFamily regular, TextStyle h1, TextStyle h2, TextStyle h3, TextStyle h4, TextStyle h5, TextStyle h6, TextStyle number1, TextStyle body1, TextStyle body2, TextStyle label1, TextStyle label2, TextStyle label3, TextStyle footer1) {
        this(h1, h2, h3, h4, h5, h6, number1, body1, body2, label1, label2, label3, footer1, label2, label3);
        Intrinsics.checkNotNullParameter(semiBold, "semiBold");
        Intrinsics.checkNotNullParameter(regular, "regular");
        Intrinsics.checkNotNullParameter(h1, "h1");
        Intrinsics.checkNotNullParameter(h2, "h2");
        Intrinsics.checkNotNullParameter(h3, "h3");
        Intrinsics.checkNotNullParameter(h4, "h4");
        Intrinsics.checkNotNullParameter(h5, "h5");
        Intrinsics.checkNotNullParameter(h6, "h6");
        Intrinsics.checkNotNullParameter(number1, "number1");
        Intrinsics.checkNotNullParameter(body1, "body1");
        Intrinsics.checkNotNullParameter(body2, "body2");
        Intrinsics.checkNotNullParameter(label1, "label1");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        Intrinsics.checkNotNullParameter(footer1, "footer1");
    }
}
