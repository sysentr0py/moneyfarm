package com.moneyfarm.core.mvi;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.core.mvi.State;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: Intent.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0016\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/mvi/Intent;", ExifInterface.LATITUDE_SOUTH, "Lcom/moneyfarm/core/mvi/State;", "", "reduce", "currentState", "(Lcom/moneyfarm/core/mvi/State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface Intent<S extends State> {
    Object reduce(S s, Continuation<? super S> continuation);
}
