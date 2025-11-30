package com.moneyfarm.sections.suitability;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.IntentCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.EntrySuitabilityItemBinding;
import com.moneyfarm.databinding.ScreenSuitabilityBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.suitability.SuitabilityActivity;
import com.moneyfarm.sections.suitability.SuitabilityViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.BottomSheetObserver;
import com.moneyfarm.ui.models.UiModelCta;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SuitabilityActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "SuitabilityFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SuitabilityActivity extends MfAbsPinActivity {
    public static final String EU_TAXONOMY_LINK = "fakeLink/sustainability/euTaxonomy";
    public static final String PARAM_CTA_REVIEW_PROFILE_KEY = "PARAM_CTA_REVIEW_PROFILE_KEY";
    public static final String PARAM_FOOTER_KEY = "PARAM_FOOTER_KEY";
    public static final String PARAM_INTRODUCTION_KEY = "PARAM_INTRODUCTION_KEY";
    public static final String PARAM_INTRODUCTION_YEARS = "PARAM_INTRODUCTION_YEARS";
    public static final String PARAM_LIST_FOOTER_KEY = "PARAM_LIST_FOOTER_KEY";
    public static final String PARAM_LIST_HEADER_KEY = "PARAM_LIST_HEADER_KEY";
    public static final String PARAM_LIST_ITEMS_KEYS = "PARAM_LIST_ITEMS_KEYS";
    public static final String PARAM_LIST_ITEMS_STATUSES = "PARAM_LIST_ITEMS_STATUSES";
    public static final String PARAM_TITLE = "PARAM_TITLE";
    public static final String PARAM_TOOLBAR_TITLE = "PARAM_TOOLBAR_TITLE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SuitabilityActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J{\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00170\u001d0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\"\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityActivity$Companion;", "", "<init>", "()V", "EU_TAXONOMY_LINK", "", SuitabilityActivity.PARAM_TOOLBAR_TITLE, SuitabilityActivity.PARAM_TITLE, SuitabilityActivity.PARAM_INTRODUCTION_KEY, SuitabilityActivity.PARAM_INTRODUCTION_YEARS, SuitabilityActivity.PARAM_LIST_HEADER_KEY, SuitabilityActivity.PARAM_LIST_ITEMS_KEYS, SuitabilityActivity.PARAM_LIST_ITEMS_STATUSES, SuitabilityActivity.PARAM_LIST_FOOTER_KEY, SuitabilityActivity.PARAM_FOOTER_KEY, SuitabilityActivity.PARAM_CTA_REVIEW_PROFILE_KEY, "launch", "", "context", "Landroid/content/Context;", "toolbarTitle", "title", "introduction", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "introductionYears", "", "listHeader", "listItems", "", "Lkotlin/Pair;", "", "listFooter", "footer", "ctaReviewProfile", "launch-xhM0F3s", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: launch-xhM0F3s, reason: not valid java name */
        public final void m20916launchxhM0F3s(Context context, String toolbarTitle, String title, String introduction, Long introductionYears, String listHeader, List<Pair<Boolean, MfSSmithersKey>> listItems, String listFooter, String footer, String ctaReviewProfile) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            Intent putExtra = new Intent(context, (Class<?>) SuitabilityActivity.class).putExtra(SuitabilityActivity.PARAM_TOOLBAR_TITLE, toolbarTitle).putExtra(SuitabilityActivity.PARAM_TITLE, title);
            if (introduction == null) {
                introduction = null;
            }
            Intent putExtra2 = putExtra.putExtra(SuitabilityActivity.PARAM_INTRODUCTION_KEY, introduction).putExtra(SuitabilityActivity.PARAM_INTRODUCTION_YEARS, introductionYears != null ? introductionYears.toString() : null);
            if (listHeader == null) {
                listHeader = null;
            }
            Intent putExtra3 = putExtra2.putExtra(SuitabilityActivity.PARAM_LIST_HEADER_KEY, listHeader);
            List<Pair<Boolean, MfSSmithersKey>> list = listItems;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MfSSmithersKey) ((Pair) it.next()).getSecond()).m12710unboximpl());
            }
            Intent putExtra4 = putExtra3.putExtra(SuitabilityActivity.PARAM_LIST_ITEMS_KEYS, arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                Boolean bool = (Boolean) ((Pair) it2.next()).getFirst();
                bool.booleanValue();
                arrayList2.add(bool);
            }
            Intent putExtra5 = putExtra4.putExtra(SuitabilityActivity.PARAM_LIST_ITEMS_STATUSES, CollectionsKt.toBooleanArray(arrayList2));
            if (listFooter == null) {
                listFooter = null;
            }
            Intent putExtra6 = putExtra5.putExtra(SuitabilityActivity.PARAM_LIST_FOOTER_KEY, listFooter);
            if (footer == null) {
                footer = null;
            }
            Intent putExtra7 = putExtra6.putExtra(SuitabilityActivity.PARAM_FOOTER_KEY, footer);
            if (ctaReviewProfile == null) {
                ctaReviewProfile = null;
            }
            context.startActivity(putExtra7.putExtra(SuitabilityActivity.PARAM_CTA_REVIEW_PROFILE_KEY, ctaReviewProfile));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        List<Boolean> emptyList;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        SuitabilityFragment.Companion companion = SuitabilityFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(PARAM_TOOLBAR_TITLE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(PARAM_TITLE);
        String str = stringExtra2 != null ? stringExtra2 : "";
        String stringExtra3 = getIntent().getStringExtra(PARAM_INTRODUCTION_KEY);
        String stringExtra4 = getIntent().getStringExtra(PARAM_INTRODUCTION_YEARS);
        String stringExtra5 = getIntent().getStringExtra(PARAM_LIST_HEADER_KEY);
        ArrayList parcelableArrayListExtra = IntentCompat.getParcelableArrayListExtra(getIntent(), PARAM_LIST_ITEMS_KEYS, String.class);
        ArrayList emptyList2 = parcelableArrayListExtra != null ? parcelableArrayListExtra : CollectionsKt.emptyList();
        boolean[] booleanArrayExtra = getIntent().getBooleanArrayExtra(PARAM_LIST_ITEMS_STATUSES);
        if (booleanArrayExtra == null || (emptyList = ArraysKt.toList(booleanArrayExtra)) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        beginTransaction.replace(i, companion.newInstance(stringExtra, str, stringExtra3, stringExtra4, stringExtra5, emptyList2, emptyList, getIntent().getStringExtra(PARAM_LIST_FOOTER_KEY), getIntent().getStringExtra(PARAM_FOOTER_KEY), getIntent().getStringExtra(PARAM_CTA_REVIEW_PROFILE_KEY))).commitAllowingStateLoss();
    }

    /* compiled from: SuitabilityActivity.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityActivity$SuitabilityFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/suitability/SuitabilityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "bottomSheetObserver", "Lcom/moneyfarm/ui/common/BottomSheetObserver;", "binding", "Lcom/moneyfarm/databinding/ScreenSuitabilityBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SuitabilityFragment extends MfAbsFragment {
        private ScreenSuitabilityBinding binding;
        private final BottomSheetObserver bottomSheetObserver;
        private final ContactUsBottomSheet contactUsBottomSheet;

        /* renamed from: viewModel$delegate, reason: from kotlin metadata */
        private final Lazy viewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public SuitabilityFragment() {
            final SuitabilityFragment suitabilityFragment = this;
            final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder viewModel_delegate$lambda$0;
                    viewModel_delegate$lambda$0 = SuitabilityActivity.SuitabilityFragment.viewModel_delegate$lambda$0(SuitabilityActivity.SuitabilityFragment.this);
                    return viewModel_delegate$lambda$0;
                }
            };
            final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function03 = null;
            this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SuitabilityViewModel>() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.suitability.SuitabilityViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final SuitabilityViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function02;
                    Function0 function05 = function03;
                    Function0 function06 = function0;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(SuitabilityViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.Generic);
            this.bottomSheetObserver = new BottomSheetObserver(suitabilityFragment);
        }

        /* compiled from: SuitabilityActivity.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityActivity$SuitabilityFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/suitability/SuitabilityActivity$SuitabilityFragment;", "toolbarTitle", "", "title", "introductionKey", "introductionYears", "listHeaderKey", "listItemsKeys", "", "listItemsStatuses", "", "listFooterKey", "footerKey", "ctaReviewProfileKey", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SuitabilityFragment newInstance(String toolbarTitle, String title, String introductionKey, String introductionYears, String listHeaderKey, List<String> listItemsKeys, List<Boolean> listItemsStatuses, String listFooterKey, String footerKey, String ctaReviewProfileKey) {
                Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(listItemsKeys, "listItemsKeys");
                Intrinsics.checkNotNullParameter(listItemsStatuses, "listItemsStatuses");
                SuitabilityFragment suitabilityFragment = new SuitabilityFragment();
                suitabilityFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SuitabilityActivity.PARAM_TOOLBAR_TITLE, toolbarTitle), TuplesKt.to(SuitabilityActivity.PARAM_TITLE, title), TuplesKt.to(SuitabilityActivity.PARAM_INTRODUCTION_KEY, introductionKey), TuplesKt.to(SuitabilityActivity.PARAM_INTRODUCTION_YEARS, introductionYears), TuplesKt.to(SuitabilityActivity.PARAM_LIST_HEADER_KEY, listHeaderKey), TuplesKt.to(SuitabilityActivity.PARAM_LIST_ITEMS_KEYS, listItemsKeys), TuplesKt.to(SuitabilityActivity.PARAM_LIST_ITEMS_STATUSES, listItemsStatuses), TuplesKt.to(SuitabilityActivity.PARAM_LIST_FOOTER_KEY, listFooterKey), TuplesKt.to(SuitabilityActivity.PARAM_FOOTER_KEY, footerKey), TuplesKt.to(SuitabilityActivity.PARAM_CTA_REVIEW_PROFILE_KEY, ctaReviewProfileKey)));
                return suitabilityFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        public final SuitabilityViewModel getViewModel() {
            return (SuitabilityViewModel) this.viewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder viewModel_delegate$lambda$0(SuitabilityFragment suitabilityFragment) {
            return ParametersHolderKt.parametersOf(suitabilityFragment.getArguments());
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenSuitabilityBinding inflate = ScreenSuitabilityBinding.inflate(getLayoutInflater(), container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenSuitabilityBinding screenSuitabilityBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            ScreenSuitabilityBinding screenSuitabilityBinding2 = this.binding;
            if (screenSuitabilityBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenSuitabilityBinding = screenSuitabilityBinding2;
            }
            LinearLayout root2 = screenSuitabilityBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            return root2;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(final View view, Bundle savedInstanceState) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getViewModel().getAppRouterNavigationLiveEvent().observe(getViewLifecycleOwner(), new SuitabilityActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$1;
                    onViewCreated$lambda$1 = SuitabilityActivity.SuitabilityFragment.onViewCreated$lambda$1(SuitabilityActivity.SuitabilityFragment.this, (AppRoute.RouteTo) obj);
                    return onViewCreated$lambda$1;
                }
            }));
            getViewModel().getShowBottomSheetLiveEvent().observe(getViewLifecycleOwner(), this.bottomSheetObserver);
            SuitabilityViewModel.UiState uiState = getViewModel().getUiState();
            MfAbsFragment.setupToolbar$default(this, uiState.getToolbarTitle(), false, 2, null);
            Toolbar toolbar = getToolbar();
            if (toolbar != null) {
                toolbar.getMenu().clear();
                toolbar.inflateMenu(R.menu.suitability_menu);
                MenuItem findItem = toolbar.getMenu().findItem(R.id.action_talk_to_us);
                ContactUsBottomSheet contactUsBottomSheet = this.contactUsBottomSheet;
                Context context = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                contactUsBottomSheet.bind(context, findItem);
                toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$$ExternalSyntheticLambda1
                    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        boolean onViewCreated$lambda$22$lambda$4$lambda$3;
                        onViewCreated$lambda$22$lambda$4$lambda$3 = SuitabilityActivity.SuitabilityFragment.onViewCreated$lambda$22$lambda$4$lambda$3(SuitabilityActivity.SuitabilityFragment.this, view, menuItem);
                        return onViewCreated$lambda$22$lambda$4$lambda$3;
                    }
                });
            }
            ScreenSuitabilityBinding screenSuitabilityBinding = this.binding;
            if (screenSuitabilityBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenSuitabilityBinding = null;
            }
            TextView title = screenSuitabilityBinding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            DSExtensionsKt.setTextAndHideIfEmpty(title, uiState.getTitle());
            MarkdownView markdownView = screenSuitabilityBinding.introduction;
            Intrinsics.checkNotNull(markdownView);
            MarkdownView markdownView2 = markdownView;
            String introduction = uiState.getIntroduction();
            if (introduction != null) {
                MarkdownView.setText$default(markdownView, introduction, null, null, 6, null);
                z = true;
            } else {
                z = false;
            }
            markdownView2.setVisibility(z ? 0 : 8);
            MarkdownView markdownView3 = screenSuitabilityBinding.listHeader;
            Intrinsics.checkNotNull(markdownView3);
            MarkdownView markdownView4 = markdownView3;
            String listHeader = uiState.getListHeader();
            if (listHeader != null) {
                MarkdownView.setText$default(markdownView3, listHeader, null, null, 6, null);
                z2 = true;
            } else {
                z2 = false;
            }
            markdownView4.setVisibility(z2 ? 0 : 8);
            LinearLayout linearLayout = screenSuitabilityBinding.listItems;
            linearLayout.removeAllViews();
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(!uiState.getListItems().isEmpty() ? 0 : 8);
            LayoutInflater from = LayoutInflater.from(linearLayout.getContext());
            for (SuitabilityViewModel.UiState.ListItem listItem : uiState.getListItems()) {
                EntrySuitabilityItemBinding inflate = EntrySuitabilityItemBinding.inflate(from, screenSuitabilityBinding.listItems, false);
                ImageView icon = inflate.icon;
                Intrinsics.checkNotNullExpressionValue(icon, "icon");
                DSExtensionsKt.setUniconsIconAndHideIfEmpty(icon, listItem.getIcon(), 12, 0, listItem.getIconColorRes());
                MarkdownView markdownView5 = inflate.markdown;
                markdownView5.setLinkColorRes(Integer.valueOf(com.moneyfarm.designSystem.R.color.TextParagraphRegular));
                MarkdownView.setText$default(markdownView5, listItem.getLabel(), null, new Function1() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean onViewCreated$lambda$22$lambda$21$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                        onViewCreated$lambda$22$lambda$21$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 = SuitabilityActivity.SuitabilityFragment.onViewCreated$lambda$22$lambda$21$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(SuitabilityActivity.SuitabilityFragment.this, (String) obj);
                        return Boolean.valueOf(onViewCreated$lambda$22$lambda$21$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9);
                    }
                }, 2, null);
                linearLayout.addView(inflate.getRoot());
            }
            MarkdownView markdownView6 = screenSuitabilityBinding.listFooter;
            Intrinsics.checkNotNull(markdownView6);
            MarkdownView markdownView7 = markdownView6;
            String listFooter = uiState.getListFooter();
            if (listFooter != null) {
                MarkdownView.setText$default(markdownView6, listFooter, null, null, 6, null);
                z3 = true;
            } else {
                z3 = false;
            }
            markdownView7.setVisibility(z3 ? 0 : 8);
            MarkdownView markdownView8 = screenSuitabilityBinding.footer;
            Intrinsics.checkNotNull(markdownView8);
            MarkdownView markdownView9 = markdownView8;
            String footer = uiState.getFooter();
            if (footer != null) {
                MarkdownView.setText$default(markdownView8, footer, null, null, 6, null);
                z4 = true;
            } else {
                z4 = false;
            }
            markdownView9.setVisibility(z4 ? 0 : 8);
            ButtonSimple buttonSimple = screenSuitabilityBinding.ctaReviewProfile;
            Intrinsics.checkNotNull(buttonSimple);
            ButtonSimple buttonSimple2 = buttonSimple;
            final UiModelCta ctaReviewProfile = uiState.getCtaReviewProfile();
            if (ctaReviewProfile != null) {
                buttonSimple.setStyle(ctaReviewProfile.getStyle());
                ButtonSimple.setText$default(buttonSimple, ctaReviewProfile.getLabel(), false, 2, null);
                buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.suitability.SuitabilityActivity$SuitabilityFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SuitabilityActivity.SuitabilityFragment.onViewCreated$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(SuitabilityActivity.SuitabilityFragment.this, ctaReviewProfile, view2);
                    }
                });
                z5 = true;
            } else {
                z5 = false;
            }
            buttonSimple2.setVisibility(z5 ? 0 : 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$1(SuitabilityFragment suitabilityFragment, AppRoute.RouteTo routeTo) {
            AppRouter appRouter = suitabilityFragment.getAppRouter();
            Context requireContext = suitabilityFragment.requireContext();
            Intrinsics.checkNotNull(routeTo);
            AppRouter.navigateTo$default(appRouter, requireContext, routeTo, false, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$22$lambda$4$lambda$3(SuitabilityFragment suitabilityFragment, View view, MenuItem menuItem) {
            SuitabilityViewModel viewModel = suitabilityFragment.getViewModel();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel.onAction(context, SuitabilityViewModel.SuitabilityAction.ContactUs.INSTANCE);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$22$lambda$21$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(SuitabilityFragment suitabilityFragment, String str) {
            if (!Intrinsics.areEqual(str, SuitabilityActivity.EU_TAXONOMY_LINK)) {
                return false;
            }
            suitabilityFragment.getViewModel().onEuTaxonomyInfo();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(SuitabilityFragment suitabilityFragment, UiModelCta uiModelCta, View view) {
            SuitabilityViewModel viewModel = suitabilityFragment.getViewModel();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewModel.onAction(context, uiModelCta.getAction());
        }
    }
}
