package com.moneyfarm.sections.account.security;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenPasscodeRequireBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.PassCodeRequireActivity;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.ScreenFormPage;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PassCodeRequireActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeRequireActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "SecurityFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PassCodeRequireActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PassCodeRequireActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeRequireActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) PassCodeRequireActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, SecurityFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: PassCodeRequireActivity.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J*\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeRequireActivity$SecurityFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenPasscodeRequireBinding;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getTitle", "", "getHeaderTitle", "", "getHeaderSubtitle", "getHeaderMarkdown", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "addItem", "formPage", "Lcom/moneyfarm/ui/ScreenFormPage;", "txt", "itemDelay", "", "currentDelay", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SecurityFragment extends MfAbsFragment {
        private ScreenPasscodeRequireBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Override // com.moneyfarm.MfAbsFragment
        protected String getHeaderSubtitle() {
            return null;
        }

        @Override // com.moneyfarm.MfAbsFragment
        protected String getHeaderTitle() {
            return null;
        }

        /* compiled from: PassCodeRequireActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/security/PassCodeRequireActivity$SecurityFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/security/PassCodeRequireActivity$SecurityFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SecurityFragment newInstance() {
                Bundle bundle = new Bundle();
                SecurityFragment securityFragment = new SecurityFragment();
                securityFragment.setArguments(bundle);
                return securityFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountRequirePasscode;
        }

        @Override // com.moneyfarm.MfAbsFragment
        public CharSequence getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16974getSettingsPasscodeFrequencyJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.MfAbsFragment
        protected String getHeaderMarkdown() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16978getSettingsPasscodeFrequencyDescriptionJxLJQgU(), new MfSParam[0]);
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenPasscodeRequireBinding inflate = ScreenPasscodeRequireBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getTitle(), false, 2, null);
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding2 = this.binding;
            if (screenPasscodeRequireBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeRequireBinding2 = null;
            }
            setupHeader(screenPasscodeRequireBinding2.formPage.getMHeader());
            long pinDelay = Datamanager.INSTANCE.getPinDelay();
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding3 = this.binding;
            if (screenPasscodeRequireBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeRequireBinding3 = null;
            }
            ScreenFormPage formPage = screenPasscodeRequireBinding3.formPage;
            Intrinsics.checkNotNullExpressionValue(formPage, "formPage");
            View addItem = addItem(formPage, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16979getSettingsPasscodeFrequencyImmediatelyJxLJQgU(), new MfSParam[0]), 0L, pinDelay);
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding4 = this.binding;
            if (screenPasscodeRequireBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeRequireBinding4 = null;
            }
            ScreenFormPage formPage2 = screenPasscodeRequireBinding4.formPage;
            Intrinsics.checkNotNullExpressionValue(formPage2, "formPage");
            View addItem2 = addItem(formPage2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16975getSettingsPasscodeFrequencyAfter30secondsJxLJQgU(), new MfSParam[0]), 30000L, pinDelay);
            if (addItem2 != null) {
                addItem = addItem2;
            }
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding5 = this.binding;
            if (screenPasscodeRequireBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeRequireBinding5 = null;
            }
            ScreenFormPage formPage3 = screenPasscodeRequireBinding5.formPage;
            Intrinsics.checkNotNullExpressionValue(formPage3, "formPage");
            View addItem3 = addItem(formPage3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16976getSettingsPasscodeFrequencyAfter60secondsJxLJQgU(), new MfSParam[0]), 60000L, pinDelay);
            if (addItem3 != null) {
                addItem = addItem3;
            }
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding6 = this.binding;
            if (screenPasscodeRequireBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenPasscodeRequireBinding6 = null;
            }
            ScreenFormPage formPage4 = screenPasscodeRequireBinding6.formPage;
            Intrinsics.checkNotNullExpressionValue(formPage4, "formPage");
            View addItem4 = addItem(formPage4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16980getSettingsPasscodeFrequencyNeverJxLJQgU(), new MfSParam[0]), -1L, pinDelay);
            if (addItem4 != null) {
                addItem = addItem4;
            }
            ScreenPasscodeRequireBinding screenPasscodeRequireBinding7 = this.binding;
            if (screenPasscodeRequireBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenPasscodeRequireBinding = screenPasscodeRequireBinding7;
            }
            screenPasscodeRequireBinding.formPage.selectWithRadioButton(addItem, true);
            return onInflateView;
        }

        private final View addItem(final ScreenFormPage formPage, CharSequence txt, final long itemDelay, long currentDelay) {
            final CellSelectionDetailed addSelection = formPage.addSelection();
            addSelection.setText(txt);
            addSelection.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.security.PassCodeRequireActivity$SecurityFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassCodeRequireActivity.SecurityFragment.addItem$lambda$0(ScreenFormPage.this, addSelection, itemDelay, view);
                }
            });
            if (itemDelay == currentDelay) {
                return addSelection;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void addItem$lambda$0(ScreenFormPage screenFormPage, CellSelectionDetailed cellSelectionDetailed, long j, View view) {
            screenFormPage.selectWithRadioButton(cellSelectionDetailed, true);
            Datamanager.INSTANCE.setPinDelay(j);
        }
    }
}
