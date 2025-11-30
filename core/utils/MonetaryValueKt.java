package com.moneyfarm.core.utils;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MonetaryValue.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a.\u0010\u0005\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\n¨\u0006\u000b"}, d2 = {"asTextFieldValue", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/text/input/TextFieldValue;", "Lcom/moneyfarm/core/utils/MonetaryValue;", "(Lcom/moneyfarm/core/utils/MonetaryValue;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/MutableState;", "handleInputChange", "", "newInput", "currentText", "onTextChanged", "Lkotlin/Function1;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MonetaryValueKt {
    public static final MutableState<TextFieldValue> asTextFieldValue(MonetaryValue monetaryValue, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(monetaryValue, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -279314286, "C(asTextFieldValue)162@6925L443:MonetaryValue.kt#k0v95l");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-279314286, i, -1, "com.moneyfarm.core.utils.asTextFieldValue (MonetaryValue.kt:162)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -2133054419, "CC(remember):MonetaryValue.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            if (Intrinsics.areEqual(monetaryValue.get_value(), BigDecimal.ZERO)) {
                str = "";
            } else {
                str = monetaryValue.get_formattedValueWithoutCurrency();
            }
            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(Intrinsics.areEqual(monetaryValue.get_value(), BigDecimal.ZERO) ? 0 : monetaryValue.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
            composer.updateRememberedValue(rememberedValue);
        }
        MutableState<TextFieldValue> mutableState = (MutableState) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return mutableState;
    }

    public static final void handleInputChange(MonetaryValue monetaryValue, TextFieldValue newInput, TextFieldValue currentText, Function1<? super TextFieldValue, Unit> onTextChanged) {
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(monetaryValue, "<this>");
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        Intrinsics.checkNotNullParameter(currentText, "currentText");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        if (newInput.getText().length() == 0) {
            onTextChanged.invoke(newInput);
            return;
        }
        if (StringsKt.isBlank(newInput.getText())) {
            return;
        }
        monetaryValue.parseMonetaryValue(newInput.getText());
        String str = monetaryValue.get_formattedValueWithoutCurrency();
        if (!Intrinsics.areEqual(newInput.getText(), currentText.getText())) {
            m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (Object) null);
        } else {
            m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, 0L, (TextRange) null, 6, (Object) null);
        }
        onTextChanged.invoke(m8529copy3r_uNRQ$default);
    }
}
