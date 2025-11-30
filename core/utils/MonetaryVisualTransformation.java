package com.moneyfarm.core.utils;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MonetaryValue.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/utils/MonetaryVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "monetaryValue", "Lcom/moneyfarm/core/utils/MonetaryValue;", "showCurrencySymbol", "", "<init>", "(Lcom/moneyfarm/core/utils/MonetaryValue;Z)V", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MonetaryVisualTransformation implements VisualTransformation {
    public static final int $stable = 0;
    private final MonetaryValue monetaryValue;
    private final boolean showCurrencySymbol;

    public MonetaryVisualTransformation(MonetaryValue monetaryValue, boolean z) {
        Intrinsics.checkNotNullParameter(monetaryValue, "monetaryValue");
        this.monetaryValue = monetaryValue;
        this.showCurrencySymbol = z;
    }

    public /* synthetic */ MonetaryVisualTransformation(MonetaryValue monetaryValue, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(monetaryValue, (i & 2) != 0 ? true : z);
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText filter(final AnnotatedString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = this.showCurrencySymbol ? this.monetaryValue.get_formattedValueWithCurrency() : this.monetaryValue.get_formattedValueWithoutCurrency();
        String currencySymbol$app_playStoreRelease = this.monetaryValue.getCurrencySymbol$app_playStoreRelease();
        Intrinsics.checkNotNullExpressionValue(currencySymbol$app_playStoreRelease, "<get-currencySymbol>(...)");
        final boolean startsWith$default = StringsKt.startsWith$default(str, currencySymbol$app_playStoreRelease, false, 2, (Object) null);
        final int length = str.length() - this.monetaryValue.get_formattedValueWithoutCurrency().length();
        return new TransformedText(new AnnotatedString(str, null, 2, null), new OffsetMapping() { // from class: com.moneyfarm.core.utils.MonetaryVisualTransformation$filter$offsetMapping$1
            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int originalToTransformed(int offset) {
                if (startsWith$default) {
                    return offset + length;
                }
                return offset > text.getText().length() ? text.getText().length() : offset;
            }

            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int transformedToOriginal(int offset) {
                if (!startsWith$default) {
                    return offset > text.getText().length() ? text.getText().length() : offset;
                }
                int i = offset - length;
                if (i < 0) {
                    return 0;
                }
                return i;
            }
        });
    }
}
