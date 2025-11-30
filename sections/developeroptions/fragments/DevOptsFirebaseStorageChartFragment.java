package com.moneyfarm.sections.developeroptions.fragments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: DevOptsFirebaseStorageChartFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageChartFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "Lkotlin/Lazy;", "uiScope", "Lkotlinx/coroutines/CoroutineScope;", "mChartView", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView;", "getMChartView", "()Lcom/moneyfarm/ui/common/PerformanceLinearChartView;", "mChartView$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "parseDouble", "", "item", "", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsFirebaseStorageChartFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: datamanager$delegate, reason: from kotlin metadata */
    private final Lazy datamanager;

    /* renamed from: mChartView$delegate, reason: from kotlin metadata */
    private final Lazy mChartView;
    private final CoroutineScope uiScope;

    /* JADX WARN: Multi-variable type inference failed */
    public DevOptsFirebaseStorageChartFragment() {
        final DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = devOptsFirebaseStorageChartFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
            }
        });
        this.uiScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.mChartView = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageChartFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PerformanceLinearChartView mChartView_delegate$lambda$0;
                mChartView_delegate$lambda$0 = DevOptsFirebaseStorageChartFragment.mChartView_delegate$lambda$0(DevOptsFirebaseStorageChartFragment.this);
                return mChartView_delegate$lambda$0;
            }
        });
    }

    public final Datamanager getDatamanager() {
        return (Datamanager) this.datamanager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PerformanceLinearChartView getMChartView() {
        return (PerformanceLinearChartView) this.mChartView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PerformanceLinearChartView mChartView_delegate$lambda$0(DevOptsFirebaseStorageChartFragment devOptsFirebaseStorageChartFragment) {
        Context requireContext = devOptsFirebaseStorageChartFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return new PerformanceLinearChartView(requireContext, null, 0, null, 14, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return DeveloperOptionsActivity.INSTANCE.setupView(this, DeveloperOptionsActivity.Mode.ChartsViewerDetail, inflater, container, getMChartView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double parseDouble(Object item) {
        if ((item instanceof Long ? (Long) item : null) != null) {
            return r0.longValue();
        }
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) item).doubleValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        BuildersKt__Builders_commonKt.launch$default(this.uiScope, null, null, new DevOptsFirebaseStorageChartFragment$onViewCreated$1(this, (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL), null), 3, null);
    }
}
