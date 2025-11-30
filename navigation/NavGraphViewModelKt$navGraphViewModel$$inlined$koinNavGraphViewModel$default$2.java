package com.moneyfarm.navigation;

import androidx.lifecycle.ViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.koin.androidx.navigation.NavGraphExtKt;

/* compiled from: NavGraphExt.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
/* loaded from: classes9.dex */
public final class NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 implements Function0<ViewModelStoreOwner> {
    final /* synthetic */ Lazy $backStackEntry$delegate;

    public NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(Lazy lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ViewModelStoreOwner invoke() {
        NavBackStackEntry m24881koinNavGraphViewModel$lambda0;
        m24881koinNavGraphViewModel$lambda0 = NavGraphExtKt.m24881koinNavGraphViewModel$lambda0(this.$backStackEntry$delegate);
        return m24881koinNavGraphViewModel$lambda0;
    }
}
