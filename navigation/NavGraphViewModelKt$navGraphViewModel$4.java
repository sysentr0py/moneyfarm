package com.moneyfarm.navigation;

import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: NavGraphViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
/* loaded from: classes9.dex */
public final class NavGraphViewModelKt$navGraphViewModel$4 implements Function0<ParametersHolder> {
    final /* synthetic */ Function0<ParametersHolder> $parameters;
    final /* synthetic */ Fragment $this_navGraphViewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public NavGraphViewModelKt$navGraphViewModel$4(Fragment fragment, Function0<? extends ParametersHolder> function0) {
        this.$this_navGraphViewModel = fragment;
        this.$parameters = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ParametersHolder invoke() {
        ParametersHolder invoke;
        List<Object> values;
        Fragment fragment = this.$this_navGraphViewModel;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<R of com.moneyfarm.navigation.NavGraphViewModelKt.navGraphViewModel>");
        ParametersHolder parametersOf = ParametersHolderKt.parametersOf(fragment);
        Function0<ParametersHolder> function0 = this.$parameters;
        if (function0 != null && (invoke = function0.invoke()) != null && (values = invoke.getValues()) != null) {
            for (Object obj : values) {
                if (obj != null) {
                    parametersOf.add(obj);
                }
            }
        }
        return parametersOf;
    }
}
