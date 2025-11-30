package com.moneyfarm.ds;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: PrivateModeDelegate.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/PrivateModeDelegate;", "", "privateModeEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getPrivateModeEnabledFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PrivateModeDelegate {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    StateFlow<Boolean> getPrivateModeEnabledFlow();

    /* compiled from: PrivateModeDelegate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ds/PrivateModeDelegate$Companion;", "", "<init>", "()V", "fromContext", "Lcom/moneyfarm/ds/PrivateModeDelegate;", "context", "Landroid/content/Context;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final PrivateModeDelegate fromContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PrivateModeDelegate privateModeDelegate = null;
            PrivateModeDelegate privateModeDelegate2 = context instanceof PrivateModeDelegate ? (PrivateModeDelegate) context : null;
            if (privateModeDelegate2 == null) {
                Object applicationContext = context.getApplicationContext();
                if (applicationContext instanceof PrivateModeDelegate) {
                    privateModeDelegate = (PrivateModeDelegate) applicationContext;
                }
            } else {
                privateModeDelegate = privateModeDelegate2;
            }
            if (privateModeDelegate != null) {
                return privateModeDelegate;
            }
            throw new IllegalArgumentException("applicationContext or current activity context must implement PrivateModeDelegate!".toString());
        }
    }
}
