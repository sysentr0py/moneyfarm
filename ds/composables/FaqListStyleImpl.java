package com.moneyfarm.ds.composables;

import androidx.compose.ui.text.TextStyle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.FaqListStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FAQList.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/FaqListStyleImpl;", "Lcom/moneyfarm/ds/composables/FaqListStyle;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "textColor", "Landroidx/compose/ui/graphics/Color;", "sizeMode", "Lcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;", "<init>", "(Landroidx/compose/ui/text/TextStyle;JLcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "getTextColor-0d7_KjU", "()J", "J", "getSizeMode", "()Lcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FaqListStyleImpl implements FaqListStyle {
    private final FaqListStyle.SizeMode sizeMode;
    private final long textColor;
    private final TextStyle textStyle;

    public /* synthetic */ FaqListStyleImpl(TextStyle textStyle, long j, FaqListStyle.SizeMode sizeMode, DefaultConstructorMarker defaultConstructorMarker) {
        this(textStyle, j, sizeMode);
    }

    private FaqListStyleImpl(TextStyle textStyle, long j, FaqListStyle.SizeMode sizeMode) {
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(sizeMode, "sizeMode");
        this.textStyle = textStyle;
        this.textColor = j;
        this.sizeMode = sizeMode;
    }

    @Override // com.moneyfarm.ds.composables.FaqListStyle
    public FaqListStyle.SizeMode getSizeMode() {
        return this.sizeMode;
    }

    @Override // com.moneyfarm.ds.composables.FaqListStyle
    /* renamed from: getTextColor-0d7_KjU, reason: from getter */
    public long getTextColor() {
        return this.textColor;
    }

    @Override // com.moneyfarm.ds.composables.FaqListStyle
    public TextStyle getTextStyle() {
        return this.textStyle;
    }
}
