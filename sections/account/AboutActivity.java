package com.moneyfarm.sections.account;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenAboutBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.AboutActivity;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.ui.CellSelectionDetailed;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: AboutActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/AboutActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "AboutFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AboutActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AboutActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/AboutActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) AboutActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, AboutFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: AboutActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/account/AboutActivity$AboutFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenAboutBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenAboutBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenAboutBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AboutFragment extends MfAbsFragment {
        public ScreenAboutBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: AboutActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/AboutActivity$AboutFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/AboutActivity$AboutFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final AboutFragment newInstance() {
                Bundle bundle = new Bundle();
                AboutFragment aboutFragment = new AboutFragment();
                aboutFragment.setArguments(bundle);
                return aboutFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountAbout;
        }

        public final ScreenAboutBinding getBinding() {
            ScreenAboutBinding screenAboutBinding = this.binding;
            if (screenAboutBinding != null) {
                return screenAboutBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenAboutBinding screenAboutBinding) {
            Intrinsics.checkNotNullParameter(screenAboutBinding, "<set-?>");
            this.binding = screenAboutBinding;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenAboutBinding inflate = ScreenAboutBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            LinearLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12711getAccountAboutUsJxLJQgU(), new MfSParam[0]), false, 2, null);
            getBinding().aboutFooter.footer.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12712getAccountAboutUsFooterJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, String.valueOf(Calendar.getInstance().get(1)))));
            CellSelectionDetailed privacyPolicy = getBinding().privacyPolicy;
            Intrinsics.checkNotNullExpressionValue(privacyPolicy, "privacyPolicy");
            onCreateView$setItem(privacyPolicy, MfSSmithersKey.INSTANCE.m12715getAccountAboutUsPrivacyPolicyJxLJQgU(), new View.OnClickListener() { // from class: com.moneyfarm.sections.account.AboutActivity$AboutFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AboutActivity.AboutFragment.onCreateView$lambda$0(AboutActivity.AboutFragment.this, view);
                }
            });
            CellSelectionDetailed termsOfService = getBinding().termsOfService;
            Intrinsics.checkNotNullExpressionValue(termsOfService, "termsOfService");
            onCreateView$setItem(termsOfService, MfSSmithersKey.INSTANCE.m12717getAccountAboutUsTermsOfServiceJxLJQgU(), new View.OnClickListener() { // from class: com.moneyfarm.sections.account.AboutActivity$AboutFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AboutActivity.AboutFragment.onCreateView$lambda$1(AboutActivity.AboutFragment.this, view);
                }
            });
            CellSelectionDetailed frameworkContract = getBinding().frameworkContract;
            Intrinsics.checkNotNullExpressionValue(frameworkContract, "frameworkContract");
            onCreateView$setItem(frameworkContract, MfSSmithersKey.INSTANCE.m12713getAccountAboutUsFrameworkContractJxLJQgU(), new View.OnClickListener() { // from class: com.moneyfarm.sections.account.AboutActivity$AboutFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AboutActivity.AboutFragment.onCreateView$lambda$2(AboutActivity.AboutFragment.this, view);
                }
            });
            CellSelectionDetailed licenses = getBinding().licenses;
            Intrinsics.checkNotNullExpressionValue(licenses, "licenses");
            onCreateView$setItem(licenses, MfSSmithersKey.INSTANCE.m12714getAccountAboutUsLicensesJxLJQgU(), new View.OnClickListener() { // from class: com.moneyfarm.sections.account.AboutActivity$AboutFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AboutActivity.AboutFragment.onCreateView$lambda$3(view);
                }
            });
            return onInflateView;
        }

        private static final void onCreateView$setItem(CellSelectionDetailed cellSelectionDetailed, String str, View.OnClickListener onClickListener) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]);
            String str2 = m12700smithersCeaDx_A;
            if (str2.length() == 0 || Intrinsics.areEqual(m12700smithersCeaDx_A, str)) {
                cellSelectionDetailed.setVisibility(8);
                return;
            }
            cellSelectionDetailed.setText(str2);
            CellSelectionDetailed.showChevron$default(cellSelectionDetailed, false, 1, null);
            cellSelectionDetailed.setVisibility(0);
            cellSelectionDetailed.setOnClickListener(onClickListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$0(AboutFragment aboutFragment, View view) {
            aboutFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14287getLinksPrivacyPolicyLinkJxLJQgU(), new MfSParam[0]))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$1(AboutFragment aboutFragment, View view) {
            aboutFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14288getLinksTermsAndConditionsJxLJQgU(), new MfSParam[0]))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$2(AboutFragment aboutFragment, View view) {
            aboutFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14286getLinksFrameworkContractJxLJQgU(), new MfSParam[0]))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$3(View view) {
            HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
            Context context = view.getContext();
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12714getAccountAboutUsLicensesJxLJQgU(), new MfSParam[0]);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(IConstantsKt.HTML_LICENSES, Arrays.copyOf(new Object[]{Datamanager.INSTANCE.getPlatform().getKey()}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            HtmlActivity.Companion.launch$default(companion, context, m12700smithersCeaDx_A, null, format, null, false, 52, null);
        }
    }
}
