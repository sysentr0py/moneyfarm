package com.moneyfarm.navigation;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: NavGraphExt.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
/* loaded from: classes9.dex */
public final class NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1 implements Function0<NavBackStackEntry> {
    final /* synthetic */ int $navGraphId;
    final /* synthetic */ Fragment $this_koinNavGraphViewModel;

    public NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(Fragment fragment, int i) {
        this.$this_koinNavGraphViewModel = fragment;
        this.$navGraphId = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final NavBackStackEntry invoke() {
        return FragmentKt.findNavController(this.$this_koinNavGraphViewModel).getBackStackEntry(this.$navGraphId);
    }
}
