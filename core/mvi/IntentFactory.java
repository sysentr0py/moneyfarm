package com.moneyfarm.core.mvi;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.core.mvi.Action;
import com.moneyfarm.core.mvi.State;
import com.salesforce.marketingcloud.UrlHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: IntentFactory.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/mvi/IntentFactory;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/moneyfarm/core/mvi/Action;", ExifInterface.LATITUDE_SOUTH, "Lcom/moneyfarm/core/mvi/State;", "", "buildIntent", "Lcom/moneyfarm/core/mvi/Intent;", UrlHandler.ACTION, "(Lcom/moneyfarm/core/mvi/Action;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface IntentFactory<A extends Action, S extends State> {
    Object buildIntent(A a2, Continuation<? super Intent<S>> continuation);
}
