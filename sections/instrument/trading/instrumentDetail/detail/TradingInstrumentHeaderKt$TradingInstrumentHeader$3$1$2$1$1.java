package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.content.ClipData;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.Clipboard;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TradingInstrumentHeader.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1", f = "TradingInstrumentHeader.kt", i = {0, 0}, l = {68}, m = "invokeSuspend", n = {g.h, "$i$a$-let-TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Clipboard $clipboardManager;
    final /* synthetic */ String $textToCopy;
    int I$0;
    Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1(String str, Clipboard clipboard, Continuation<? super TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1> continuation) {
        super(2, continuation);
        this.$textToCopy = str;
        this.$clipboardManager = clipboard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1(this.$textToCopy, this.$clipboardManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$textToCopy;
            if (str != null) {
                Clipboard clipboard = this.$clipboardManager;
                String str2 = str;
                ClipData newPlainText = ClipData.newPlainText(str2, str2);
                Intrinsics.checkNotNullExpressionValue(newPlainText, "newPlainText(...)");
                ClipEntry clipEntry = new ClipEntry(newPlainText);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.I$0 = 0;
                this.label = 1;
                if (clipboard.setClipEntry(clipEntry, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
