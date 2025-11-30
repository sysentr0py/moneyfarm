package com.moneyfarm.sections.thematics.fragments.recap;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenThematicsRecapPastPerfDetailStepBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.AbsThematicsFragment;
import com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: ThematicsPastPerfDetailFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsPastPerfDetailFragment;", "Lcom/moneyfarm/sections/thematics/fragments/AbsThematicsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenThematicsRecapPastPerfDetailStepBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenThematicsRecapPastPerfDetailStepBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenThematicsRecapPastPerfDetailStepBinding;)V", "getPastPerformanceDataUseCase", "Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase;", "getGetPastPerformanceDataUseCase", "()Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase;", "getPastPerformanceDataUseCase$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsPastPerfDetailFragment extends AbsThematicsFragment {
    public static final int $stable = 8;
    public ScreenThematicsRecapPastPerfDetailStepBinding binding;

    /* renamed from: getPastPerformanceDataUseCase$delegate, reason: from kotlin metadata */
    private final Lazy getPastPerformanceDataUseCase;

    /* JADX WARN: Multi-variable type inference failed */
    public ThematicsPastPerfDetailFragment() {
        final ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.getPastPerformanceDataUseCase = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<GetPastPerformanceDataUseCase>() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final GetPastPerformanceDataUseCase invoke() {
                ComponentCallbacks componentCallbacks = thematicsPastPerfDetailFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(GetPastPerformanceDataUseCase.class), qualifier, objArr);
            }
        });
    }

    public final ScreenThematicsRecapPastPerfDetailStepBinding getBinding() {
        ScreenThematicsRecapPastPerfDetailStepBinding screenThematicsRecapPastPerfDetailStepBinding = this.binding;
        if (screenThematicsRecapPastPerfDetailStepBinding != null) {
            return screenThematicsRecapPastPerfDetailStepBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(ScreenThematicsRecapPastPerfDetailStepBinding screenThematicsRecapPastPerfDetailStepBinding) {
        Intrinsics.checkNotNullParameter(screenThematicsRecapPastPerfDetailStepBinding, "<set-?>");
        this.binding = screenThematicsRecapPastPerfDetailStepBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GetPastPerformanceDataUseCase getGetPastPerformanceDataUseCase() {
        return (GetPastPerformanceDataUseCase) this.getPastPerformanceDataUseCase.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenThematicsRecapPastPerfDetailStepBinding inflate = ScreenThematicsRecapPastPerfDetailStepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        NestedScrollView root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17410x924ec764(), new MfSParam[0]));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ThematicsPastPerfDetailFragment$onViewCreated$1(this, null), 3, null);
    }
}
