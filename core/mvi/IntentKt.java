package com.moneyfarm.core.mvi;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Intent.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aD\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"intent", "Lcom/moneyfarm/core/mvi/Intent;", ExifInterface.LATITUDE_SOUTH, "Lcom/moneyfarm/core/mvi/State;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lcom/moneyfarm/core/mvi/Intent;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IntentKt {
    public static final <S extends State> Intent<S> intent(final Function2<? super S, ? super Continuation<? super S>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new Intent() { // from class: com.moneyfarm.core.mvi.IntentKt$intent$1
            @Override // com.moneyfarm.core.mvi.Intent
            public final Object reduce(S s, Continuation<? super S> continuation) {
                return block.invoke(s, continuation);
            }
        };
    }
}
