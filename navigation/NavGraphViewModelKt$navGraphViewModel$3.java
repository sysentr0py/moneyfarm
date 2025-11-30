package com.moneyfarm.navigation;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.navigation.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: NavGraphViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
/* loaded from: classes9.dex */
public final class NavGraphViewModelKt$navGraphViewModel$3 implements Function0<ViewModelStoreOwner> {
    final /* synthetic */ String $graphName;
    final /* synthetic */ Fragment $this_navGraphViewModel;

    public NavGraphViewModelKt$navGraphViewModel$3(Fragment fragment, String str) {
        this.$this_navGraphViewModel = fragment;
        this.$graphName = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ViewModelStoreOwner invoke() {
        return FragmentKt.findNavController(this.$this_navGraphViewModel).getBackStackEntry(this.$graphName);
    }
}
