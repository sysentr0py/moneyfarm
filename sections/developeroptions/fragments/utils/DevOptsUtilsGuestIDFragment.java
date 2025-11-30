package com.moneyfarm.sections.developeroptions.fragments.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.snackbar.Snackbar;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: DevOptsUtilsGuestIDFragment.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsGuestIDFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mPreferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getMPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "mPreferencesManager$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsGuestIDFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: mPreferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy mPreferencesManager;

    /* JADX WARN: Multi-variable type inference failed */
    public DevOptsUtilsGuestIDFragment() {
        final DevOptsUtilsGuestIDFragment devOptsUtilsGuestIDFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mPreferencesManager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsGuestIDFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                ComponentCallbacks componentCallbacks = devOptsUtilsGuestIDFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier, objArr);
            }
        });
    }

    private final PreferencesManager getMPreferencesManager() {
        return (PreferencesManager) this.mPreferencesManager.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.GuestID;
        ScrollView scrollView = new ScrollView(container.getContext());
        LinearLayout linearLayout = new LinearLayout(scrollView.getContext());
        LinearLayout linearLayout2 = linearLayout;
        isNotAttached.setupPadding(linearLayout2, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin16));
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText("Current GuestID (tap to copy)");
        cellFormItemSelectionDetailed.setText(getMPreferencesManager().getGuestId());
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsGuestIDFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsUtilsGuestIDFragment.onCreateView$lambda$3$lambda$2$lambda$1$lambda$0(DevOptsUtilsGuestIDFragment.this, view);
            }
        });
        linearLayout.addView(cellFormItemSelectionDetailed);
        scrollView.addView(linearLayout2);
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, scrollView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3$lambda$2$lambda$1$lambda$0(DevOptsUtilsGuestIDFragment devOptsUtilsGuestIDFragment, View view) {
        Object systemService = view.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("GuestID", devOptsUtilsGuestIDFragment.getMPreferencesManager().getGuestId()));
        Snackbar.make(view, "GuestID copied to clipboard", -1).show();
    }
}
