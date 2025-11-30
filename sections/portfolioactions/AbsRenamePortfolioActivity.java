package com.moneyfarm.sections.portfolioactions;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenRenamePortfolioBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.PortfolioExtrasKeys;
import com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InputBaseField;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AbsRenamePortfolioActivity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/AbsRenamePortfolioActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "getFragment", "Lcom/moneyfarm/sections/portfolioactions/AbsRenamePortfolioActivity$AbsRenamePortfolioFragment;", "portfolioName", "", "portfolioId", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "AbsRenamePortfolioFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsRenamePortfolioActivity extends MfAbsPinActivity {
    public static final int $stable = 8;

    public abstract AbsRenamePortfolioFragment getFragment(String portfolioName, String portfolioId);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, getFragment(getIntent().getStringExtra(PortfolioExtrasKeys.PARAM_NAME), getIntent().getStringExtra("PARAM_ID"))).commitAllowingStateLoss();
    }

    /* compiled from: AbsRenamePortfolioActivity.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\nH&J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolioactions/AbsRenamePortfolioActivity$AbsRenamePortfolioFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "onRename", "", "newName", "", "onObserve", "observer", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "portfolioName", "binding", "Lcom/moneyfarm/databinding/ScreenRenamePortfolioBinding;", "portfolioRenameObserver", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onNameChanged", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class AbsRenamePortfolioFragment extends MfAbsFragment {
        public static final int $stable = 8;
        private ScreenRenamePortfolioBinding binding;
        private String portfolioName;
        private final Observer<LiveDataResult<Unit>> portfolioRenameObserver = new Observer() { // from class: com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity$AbsRenamePortfolioFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.portfolioRenameObserver$lambda$0(AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.this, (LiveDataResult) obj);
            }
        };

        public abstract void onObserve(Observer<LiveDataResult<Unit>> observer);

        public abstract void onRename(String newName);

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void portfolioRenameObserver$lambda$0(AbsRenamePortfolioFragment absRenamePortfolioFragment, LiveDataResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof LiveDataResult.Loading) {
                absRenamePortfolioFragment.setLoading(true);
                return;
            }
            if (result instanceof LiveDataResult.Success) {
                absRenamePortfolioFragment.setLoading(false);
                absRenamePortfolioFragment.updateMeAndRelaunchDashboard();
            } else {
                if (!(result instanceof LiveDataResult.ErrorException) && !(result instanceof LiveDataResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                absRenamePortfolioFragment.setLoading(false);
            }
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Bundle arguments = getArguments();
            this.portfolioName = arguments != null ? arguments.getString(PortfolioExtrasKeys.PARAM_NAME) : null;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenRenamePortfolioBinding inflate = ScreenRenamePortfolioBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14933getPortfolioActionsRenamePortfolioTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding2 = this.binding;
            if (screenRenamePortfolioBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding2 = null;
            }
            screenRenamePortfolioBinding2.header.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14932getPortfolioActionsRenamePortfolioMessageJxLJQgU(), new MfSParam[0]));
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding3 = this.binding;
            if (screenRenamePortfolioBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding3 = null;
            }
            ButtonSimple.setText$default(screenRenamePortfolioBinding3.btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding4 = this.binding;
            if (screenRenamePortfolioBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding4 = null;
            }
            screenRenamePortfolioBinding4.portfolioName.setHintText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14931getPortfolioActionsRenamePortfolioHintJxLJQgU(), new MfSParam[0]));
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding5 = this.binding;
            if (screenRenamePortfolioBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding5 = null;
            }
            screenRenamePortfolioBinding5.portfolioName.getInput().setInputType(147456);
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding6 = this.binding;
            if (screenRenamePortfolioBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding6 = null;
            }
            screenRenamePortfolioBinding6.portfolioName.getInput().setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding7 = this.binding;
            if (screenRenamePortfolioBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding7 = null;
            }
            screenRenamePortfolioBinding7.portfolioName.setOnTextChanged(new Function4() { // from class: com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity$AbsRenamePortfolioFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit onCreateView$lambda$1;
                    onCreateView$lambda$1 = AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.onCreateView$lambda$1(AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                    return onCreateView$lambda$1;
                }
            });
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding8 = this.binding;
            if (screenRenamePortfolioBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding8 = null;
            }
            screenRenamePortfolioBinding8.portfolioName.setText(this.portfolioName);
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding9 = this.binding;
            if (screenRenamePortfolioBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenRenamePortfolioBinding = screenRenamePortfolioBinding9;
            }
            screenRenamePortfolioBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioactions.AbsRenamePortfolioActivity$AbsRenamePortfolioFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.onCreateView$lambda$2(AbsRenamePortfolioActivity.AbsRenamePortfolioFragment.this, view);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateView$lambda$1(AbsRenamePortfolioFragment absRenamePortfolioFragment, CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            absRenamePortfolioFragment.onNameChanged(StringsKt.trim(charSequence).toString());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$2(AbsRenamePortfolioFragment absRenamePortfolioFragment, View view) {
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding = absRenamePortfolioFragment.binding;
            if (screenRenamePortfolioBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding = null;
            }
            absRenamePortfolioFragment.onRename(StringsKt.trim(screenRenamePortfolioBinding.portfolioName.getText()).toString());
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            onObserve(this.portfolioRenameObserver);
        }

        @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding = this.binding;
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding2 = null;
            if (screenRenamePortfolioBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding = null;
            }
            InputBaseField.showKeyboard$default(screenRenamePortfolioBinding.portfolioName, null, 1, null);
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding3 = this.binding;
            if (screenRenamePortfolioBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenRenamePortfolioBinding2 = screenRenamePortfolioBinding3;
            }
            onNameChanged(StringsKt.trim(screenRenamePortfolioBinding2.portfolioName.getText()).toString());
        }

        private final void onNameChanged(String newName) {
            ScreenRenamePortfolioBinding screenRenamePortfolioBinding = this.binding;
            if (screenRenamePortfolioBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenRenamePortfolioBinding = null;
            }
            screenRenamePortfolioBinding.btnContinue.setEnabled(newName.length() > 0 && !Intrinsics.areEqual(newName, this.portfolioName));
        }
    }
}
