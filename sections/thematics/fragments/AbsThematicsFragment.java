package com.moneyfarm.sections.thematics.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
import com.moneyfarm.navigation.NavGraphViewModelKt$navGraphViewModel$2;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.thematics.ThematicsRoute;
import com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AbsThematicsFragment.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0004R\u001b\u0010\u0005\u001a\u00020\u00068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "thematicFlowViewModel", "Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowViewModel;", "getThematicFlowViewModel", "()Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowViewModel;", "thematicFlowViewModel$delegate", "Lkotlin/Lazy;", "setupMargins", "", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsThematicsFragment extends AbsNavigationFlowFragment<ThematicsRoute> {
    public static final int $stable = 8;

    /* renamed from: thematicFlowViewModel$delegate, reason: from kotlin metadata */
    private final Lazy thematicFlowViewModel;

    public AbsThematicsFragment() {
        final AbsThematicsFragment absThematicsFragment = this;
        int i = R.id.thematics_nav;
        if (!(absThematicsFragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        final NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(absThematicsFragment, null);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(absThematicsFragment, i));
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        final NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        final Qualifier qualifier = null;
        this.thematicFlowViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThematicsFlowViewModel>() { // from class: com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment$special$$inlined$navGraphViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ThematicsFlowViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2;
                Function0 function02 = navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3;
                Function0 function03 = navGraphViewModelKt$navGraphViewModel$2;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                if (function02 == null || (defaultViewModelCreationExtras = (CreationExtras) function02.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThematicsFlowViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function03, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ThematicsFlowViewModel getThematicFlowViewModel() {
        return (ThematicsFlowViewModel) this.thematicFlowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setupMargins(HeaderSimpleMarkdown headerSimpleMarkdown) {
        Intrinsics.checkNotNullParameter(headerSimpleMarkdown, "<this>");
        headerSimpleMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
    }
}
