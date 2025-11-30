package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.sections.pension.transferonly.screens.TOValue;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOValueScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$TOValueScreen$1$1", f = "TOValueScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOValueScreenKt$TOValueScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MonetaryValue $totalMonetaryValue;
    final /* synthetic */ MutableState<TextFieldValue> $totalValue$delegate;
    final /* synthetic */ State<TOValue.State> $uiState$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOValueScreenKt$TOValueScreen$1$1(MonetaryValue monetaryValue, State<TOValue.State> state, MutableState<TextFieldValue> mutableState, Continuation<? super TOValueScreenKt$TOValueScreen$1$1> continuation) {
        super(2, continuation);
        this.$totalMonetaryValue = monetaryValue;
        this.$uiState$delegate = state;
        this.$totalValue$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOValueScreenKt$TOValueScreen$1$1(this.$totalMonetaryValue, this.$uiState$delegate, this.$totalValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOValueScreenKt$TOValueScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TOValue.State TOValueScreen$lambda$0;
        TOValue.State TOValueScreen$lambda$02;
        String str;
        String str2;
        TextFieldValue TOValueScreen$lambda$10;
        TOValue.State TOValueScreen$lambda$03;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MonetaryValue monetaryValue = this.$totalMonetaryValue;
        TOValueScreen$lambda$0 = TOValueScreenKt.TOValueScreen$lambda$0(this.$uiState$delegate);
        BigDecimal totalValue = TOValueScreen$lambda$0.getTotalValue();
        if (totalValue == null) {
            totalValue = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(totalValue);
        monetaryValue.setValue(totalValue);
        TOValueScreen$lambda$02 = TOValueScreenKt.TOValueScreen$lambda$0(this.$uiState$delegate);
        if (TOValueScreen$lambda$02.getTotalValue() != null) {
            TOValueScreen$lambda$03 = TOValueScreenKt.TOValueScreen$lambda$0(this.$uiState$delegate);
            if (!Intrinsics.areEqual(TOValueScreen$lambda$03.getTotalValue(), BigDecimal.ZERO)) {
                str = this.$totalMonetaryValue.get_formattedValueWithoutCurrency();
                str2 = str;
                TOValueScreen$lambda$10 = TOValueScreenKt.TOValueScreen$lambda$10(this.$totalValue$delegate);
                if (!Intrinsics.areEqual(TOValueScreen$lambda$10.getText(), str2)) {
                    this.$totalValue$delegate.setValue(new TextFieldValue(str2, TextRangeKt.TextRange(str2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
                }
                return Unit.INSTANCE;
            }
        }
        str = "";
        str2 = str;
        TOValueScreen$lambda$10 = TOValueScreenKt.TOValueScreen$lambda$10(this.$totalValue$delegate);
        if (!Intrinsics.areEqual(TOValueScreen$lambda$10.getText(), str2)) {
        }
        return Unit.INSTANCE;
    }
}
