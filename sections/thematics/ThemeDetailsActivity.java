package com.moneyfarm.sections.thematics;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.UiComponentThemeDetailsDialogBinding;
import com.moneyfarm.databinding.UiComponentThemeDetailsPageBinding;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.ThemeDetailsActivity;
import com.moneyfarm.sections.thematics.ThemeDetailsViewModel;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FadingToolbar;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ThemeDetailsActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0003\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ThemeDetailsFragment", "ThemeDetailsPageFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeDetailsActivity extends MfAbsPinActivity {
    public static final String AVAILABLE_THEMES = "AVAILABLE_THEMES";
    public static final String SELECTED_THEMES = "SELECTED_THEMES";
    public static final String THEME_ID = "THEME_ID";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ThemeDetailsActivity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\u0010\u000fJL\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$Companion;", "", "<init>", "()V", ThemeDetailsActivity.THEME_ID, "", ThemeDetailsActivity.SELECTED_THEMES, ThemeDetailsActivity.AVAILABLE_THEMES, "launch", "", "context", "Landroid/content/Context;", "themeId", "selectedThemes", "", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;)V", "launchForResult", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "availableThemes", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/Theme;", "Lkotlin/collections/ArrayList;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String themeId, String[] selectedThemes) {
            Intrinsics.checkNotNullParameter(themeId, "themeId");
            Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ThemeDetailsActivity.class).putExtra(ThemeDetailsActivity.THEME_ID, themeId).putExtra(ThemeDetailsActivity.SELECTED_THEMES, selectedThemes));
            }
        }

        public final void launchForResult(Context context, ActivityResultLauncher<Intent> resultLauncher, ArrayList<Theme> availableThemes, List<String> selectedThemes, String themeId) {
            Intrinsics.checkNotNullParameter(resultLauncher, "resultLauncher");
            Intrinsics.checkNotNullParameter(availableThemes, "availableThemes");
            Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
            Intrinsics.checkNotNullParameter(themeId, "themeId");
            Intent putExtra = new Intent(context, (Class<?>) ThemeDetailsActivity.class).putExtra(ThemeDetailsActivity.THEME_ID, themeId).putExtra(ThemeDetailsActivity.AVAILABLE_THEMES, availableThemes).putExtra(ThemeDetailsActivity.SELECTED_THEMES, new ArrayList(selectedThemes));
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            resultLauncher.launch(putExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback(getOnBackPressedDispatcher(), this, true, new Function1() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = ThemeDetailsActivity.onCreate$lambda$0(ThemeDetailsActivity.this, (OnBackPressedCallback) obj);
                return onCreate$lambda$0;
            }
        });
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        ThemeDetailsFragment.Companion companion = ThemeDetailsFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra(THEME_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        ArrayList<Theme> parcelableArrayListExtra = IntentCompat.getParcelableArrayListExtra(getIntent(), AVAILABLE_THEMES, Theme.class);
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList<>();
        }
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(SELECTED_THEMES);
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        beginTransaction.replace(i, companion.newInstance(stringExtra, parcelableArrayListExtra, stringArrayListExtra)).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(ThemeDetailsActivity themeDetailsActivity, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        addCallback.setEnabled(false);
        themeDetailsActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* compiled from: ThemeDetailsActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/UiComponentThemeDetailsDialogBinding;", "mThemeDetailsViewModel", "Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel;", "getMThemeDetailsViewModel", "()Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel;", "mThemeDetailsViewModel$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ThemeDetailsFragment extends MfAbsFragment {
        private UiComponentThemeDetailsDialogBinding binding;

        /* renamed from: mThemeDetailsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mThemeDetailsViewModel;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public ThemeDetailsFragment() {
            final ThemeDetailsFragment themeDetailsFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mThemeDetailsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThemeDetailsViewModel>() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.thematics.ThemeDetailsViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final ThemeDetailsViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                    ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                        if (componentActivity != null) {
                            defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                        }
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThemeDetailsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        /* compiled from: ThemeDetailsActivity.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\tj\b\u0012\u0004\u0012\u00020\u0007`\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsFragment;", "themeId", "", "availableThemes", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/Theme;", "Lkotlin/collections/ArrayList;", "selectedThemes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ThemeDetailsFragment newInstance(String themeId, ArrayList<Theme> availableThemes, ArrayList<String> selectedThemes) {
                Intrinsics.checkNotNullParameter(themeId, "themeId");
                Intrinsics.checkNotNullParameter(availableThemes, "availableThemes");
                Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
                ThemeDetailsFragment themeDetailsFragment = new ThemeDetailsFragment();
                Bundle bundle = new Bundle();
                bundle.putString(ThemeDetailsActivity.THEME_ID, themeId);
                bundle.putParcelableArrayList(ThemeDetailsActivity.AVAILABLE_THEMES, availableThemes);
                bundle.putStringArrayList(ThemeDetailsActivity.SELECTED_THEMES, selectedThemes);
                themeDetailsFragment.setArguments(bundle);
                return themeDetailsFragment;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ThemeDetailsViewModel getMThemeDetailsViewModel() {
            return (ThemeDetailsViewModel) this.mThemeDetailsViewModel.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.PortfolioSelection;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            UiComponentThemeDetailsDialogBinding inflate = UiComponentThemeDetailsDialogBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final View onInflateView = onInflateView(root);
            ViewCompat.setOnApplyWindowInsetsListener(onInflateView, new OnApplyWindowInsetsListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$$ExternalSyntheticLambda4
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat onCreateView$lambda$1;
                    onCreateView$lambda$1 = ThemeDetailsActivity.ThemeDetailsFragment.onCreateView$lambda$1(ThemeDetailsActivity.ThemeDetailsFragment.this, onInflateView, view, windowInsetsCompat);
                    return onCreateView$lambda$1;
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WindowInsetsCompat onCreateView$lambda$1(ThemeDetailsFragment themeDetailsFragment, View view, View view2, WindowInsetsCompat windowInsets) {
            Intrinsics.checkNotNullParameter(view2, "<unused var>");
            Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding = themeDetailsFragment.binding;
            if (uiComponentThemeDetailsDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding = null;
            }
            View findViewById = uiComponentThemeDetailsDialogBinding.fadingToolbar.findViewById(R.id.ctaIcon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            findViewById.setPadding(findViewById.getPaddingLeft(), insets.top, findViewById.getPaddingRight(), findViewById.getPaddingBottom());
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding2 = themeDetailsFragment.binding;
            if (uiComponentThemeDetailsDialogBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding2 = null;
            }
            ConstraintLayout root = uiComponentThemeDetailsDialogBinding2.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), insets.bottom);
            if (Build.VERSION.SDK_INT < 30) {
                ViewCompat.setOnApplyWindowInsetsListener(view, null);
            }
            return WindowInsetsCompat.CONSUMED;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            String str;
            Collection<? extends String> emptyList;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString(ThemeDetailsActivity.THEME_ID)) == null) {
                str = "";
            }
            ThemeDetailsViewModel mThemeDetailsViewModel = getMThemeDetailsViewModel();
            Bundle arguments2 = getArguments();
            if (arguments2 == null) {
                arguments2 = BundleKt.bundleOf();
            }
            ArrayList parcelableArrayList = BundleCompat.getParcelableArrayList(arguments2, ThemeDetailsActivity.AVAILABLE_THEMES, Theme.class);
            mThemeDetailsViewModel.createAvailableThemes(parcelableArrayList != null ? parcelableArrayList : CollectionsKt.emptyList());
            ArrayList<String> addedThemes = getMThemeDetailsViewModel().getAddedThemes();
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (emptyList = arguments3.getStringArrayList(ThemeDetailsActivity.SELECTED_THEMES)) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            addedThemes.addAll(emptyList);
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding = this.binding;
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding2 = null;
            if (uiComponentThemeDetailsDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding = null;
            }
            uiComponentThemeDetailsDialogBinding.fadingToolbar.setupComponent(new FadingToolbar.ToolbarIcon(HugeIcons.INSTANCE.getIcon("cancel-01"), new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ThemeDetailsActivity.ThemeDetailsFragment.onViewCreated$lambda$3$lambda$2(ThemeDetailsActivity.ThemeDetailsFragment.this, view2);
                }
            }), 56);
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding3 = this.binding;
            if (uiComponentThemeDetailsDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding3 = null;
            }
            ViewPager2 viewPager2 = uiComponentThemeDetailsDialogBinding3.pager;
            viewPager2.setOffscreenPageLimit(getMThemeDetailsViewModel().getAvailableThemes().size());
            final FragmentManager childFragmentManager = getChildFragmentManager();
            final Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
            viewPager2.setAdapter(new FragmentStateAdapter(childFragmentManager, lifecycle) { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$onViewCreated$2$1
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int position) {
                    ThemeDetailsViewModel mThemeDetailsViewModel2;
                    ThemeDetailsViewModel mThemeDetailsViewModel3;
                    ThemeDetailsActivity.ThemeDetailsPageFragment.Companion companion = ThemeDetailsActivity.ThemeDetailsPageFragment.INSTANCE;
                    mThemeDetailsViewModel2 = ThemeDetailsActivity.ThemeDetailsFragment.this.getMThemeDetailsViewModel();
                    String id = mThemeDetailsViewModel2.getAvailableThemes().get(position).getId();
                    mThemeDetailsViewModel3 = ThemeDetailsActivity.ThemeDetailsFragment.this.getMThemeDetailsViewModel();
                    return companion.newInstance(position, id, mThemeDetailsViewModel3.isThemeESG(position));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getGlobalSize() {
                    ThemeDetailsViewModel mThemeDetailsViewModel2;
                    mThemeDetailsViewModel2 = ThemeDetailsActivity.ThemeDetailsFragment.this.getMThemeDetailsViewModel();
                    return mThemeDetailsViewModel2.getAvailableThemes().size();
                }
            });
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$onViewCreated$2$2
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    ThemeDetailsViewModel mThemeDetailsViewModel2;
                    ThemeDetailsViewModel mThemeDetailsViewModel3;
                    super.onPageSelected(position);
                    mThemeDetailsViewModel2 = ThemeDetailsActivity.ThemeDetailsFragment.this.getMThemeDetailsViewModel();
                    MutableLiveData<String> themePageLiveData = mThemeDetailsViewModel2.getThemePageLiveData();
                    mThemeDetailsViewModel3 = ThemeDetailsActivity.ThemeDetailsFragment.this.getMThemeDetailsViewModel();
                    themePageLiveData.setValue(mThemeDetailsViewModel3.getAvailableThemes().get(position).getId());
                }
            });
            viewPager2.setCurrentItem(getMThemeDetailsViewModel().getThemePosition(str), false);
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding4 = this.binding;
            if (uiComponentThemeDetailsDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding4 = null;
            }
            uiComponentThemeDetailsDialogBinding4.textViewIndicatorLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17361getThematicsDetailsIndicatorsLabelJxLJQgU(), new MfSParam[0]));
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding5 = this.binding;
            if (uiComponentThemeDetailsDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsDialogBinding5 = null;
            }
            TabLayout tabLayout = uiComponentThemeDetailsDialogBinding5.pagerIndicator;
            UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding6 = this.binding;
            if (uiComponentThemeDetailsDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentThemeDetailsDialogBinding2 = uiComponentThemeDetailsDialogBinding6;
            }
            new TabLayoutMediator(tabLayout, uiComponentThemeDetailsDialogBinding2.pager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$$ExternalSyntheticLambda2
                @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                public final void onConfigureTab(TabLayout.Tab tab, int i) {
                    Intrinsics.checkNotNullParameter(tab, "<unused var>");
                }
            }).attach();
            getMThemeDetailsViewModel().getThemePageLiveData().observe(getViewLifecycleOwner(), new ThemeDetailsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$8;
                    onViewCreated$lambda$8 = ThemeDetailsActivity.ThemeDetailsFragment.onViewCreated$lambda$8(ThemeDetailsActivity.ThemeDetailsFragment.this, (String) obj);
                    return onViewCreated$lambda$8;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$3$lambda$2(ThemeDetailsFragment themeDetailsFragment, View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            FragmentActivity activity = themeDetailsFragment.getActivity();
            if (activity != null) {
                activity.setResult(-1, new Intent().putStringArrayListExtra(ThemeDetailsActivity.SELECTED_THEMES, themeDetailsFragment.getMThemeDetailsViewModel().getAddedThemes()));
            }
            FragmentActivity activity2 = themeDetailsFragment.getActivity();
            if (activity2 == null || (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.onBackPressed();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$8(final ThemeDetailsFragment themeDetailsFragment, final String str) {
            if (str != null) {
                boolean isThemeAdded = themeDetailsFragment.getMThemeDetailsViewModel().isThemeAdded(str);
                UiComponentThemeDetailsDialogBinding uiComponentThemeDetailsDialogBinding = themeDetailsFragment.binding;
                if (uiComponentThemeDetailsDialogBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    uiComponentThemeDetailsDialogBinding = null;
                }
                final ButtonSimple buttonSimple = uiComponentThemeDetailsDialogBinding.ctaAddRemoveTheme;
                MfS.Companion companion = MfS.INSTANCE;
                MfSSmithersKey.Companion companion2 = MfSSmithersKey.INSTANCE;
                ButtonSimple.setText$default(buttonSimple, isThemeAdded ? companion.m12700smithersCeaDx_A(companion2.m17358getThematicsActionsRemoveJxLJQgU(), new MfSParam[0]) : companion.m12700smithersCeaDx_A(companion2.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), false, 2, null);
                buttonSimple.setStyle(isThemeAdded ? ButtonSimple.Style.Secondary.INSTANCE : ButtonSimple.Style.Primary.INSTANCE);
                buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ThemeDetailsActivity.ThemeDetailsFragment.onViewCreated$lambda$8$lambda$7$lambda$6(ThemeDetailsActivity.ThemeDetailsFragment.this, str, buttonSimple, view);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$8$lambda$7$lambda$6(ThemeDetailsFragment themeDetailsFragment, String str, ButtonSimple buttonSimple, View view) {
            boolean isThemeAdded = themeDetailsFragment.getMThemeDetailsViewModel().isThemeAdded(str);
            ArrayList<String> addedThemes = themeDetailsFragment.getMThemeDetailsViewModel().getAddedThemes();
            if (isThemeAdded) {
                addedThemes.remove(str);
            } else {
                addedThemes.add(str);
            }
            MfS.Companion companion = MfS.INSTANCE;
            MfSSmithersKey.Companion companion2 = MfSSmithersKey.INSTANCE;
            ButtonSimple.setText$default(buttonSimple, isThemeAdded ? companion.m12700smithersCeaDx_A(companion2.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]) : companion.m12700smithersCeaDx_A(companion2.m17358getThematicsActionsRemoveJxLJQgU(), new MfSParam[0]), false, 2, null);
            buttonSimple.setStyle(isThemeAdded ? ButtonSimple.Style.Primary.INSTANCE : ButtonSimple.Style.Secondary.INSTANCE);
        }
    }

    /* compiled from: ThemeDetailsActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsPageFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/UiComponentThemeDetailsPageBinding;", "mThemeDetailsViewModel", "Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel;", "getMThemeDetailsViewModel", "()Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel;", "mThemeDetailsViewModel$delegate", "Lkotlin/Lazy;", "themeID", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ThemeDetailsPageFragment extends Fragment {
        private static final String IS_ESG = "IS_ESG";
        private static final String ITEM_POSITION = "ITEM_POSITION";
        private static final String THEME_ID = "THEME_ID";
        private UiComponentThemeDetailsPageBinding binding;

        /* renamed from: mThemeDetailsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mThemeDetailsViewModel;
        private String themeID;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public ThemeDetailsPageFragment() {
            final ThemeDetailsPageFragment themeDetailsPageFragment = this;
            final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsPageFragment$special$$inlined$activityViewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final FragmentActivity invoke() {
                    return Fragment.this.requireActivity();
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mThemeDetailsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ThemeDetailsViewModel>() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsPageFragment$special$$inlined$activityViewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.thematics.ThemeDetailsViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final ThemeDetailsViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) function04.invoke();
                    ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        ComponentActivity componentActivity = viewModelStoreOwner instanceof ComponentActivity ? (ComponentActivity) viewModelStoreOwner : null;
                        if (componentActivity != null) {
                            defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                        }
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ThemeDetailsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
        }

        private final ThemeDetailsViewModel getMThemeDetailsViewModel() {
            return (ThemeDetailsViewModel) this.mThemeDetailsViewModel.getValue();
        }

        /* compiled from: ThemeDetailsActivity.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsPageFragment$Companion;", "", "<init>", "()V", ThemeDetailsPageFragment.ITEM_POSITION, "", "THEME_ID", ThemeDetailsPageFragment.IS_ESG, "newInstance", "Lcom/moneyfarm/sections/thematics/ThemeDetailsActivity$ThemeDetailsPageFragment;", "position", "", "themeID", "isESG", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ThemeDetailsPageFragment newInstance(int position, String themeID, boolean isESG) {
                Intrinsics.checkNotNullParameter(themeID, "themeID");
                ThemeDetailsPageFragment themeDetailsPageFragment = new ThemeDetailsPageFragment();
                Bundle bundle = new Bundle();
                bundle.putInt(ThemeDetailsPageFragment.ITEM_POSITION, position);
                bundle.putString("THEME_ID", themeID);
                bundle.putBoolean(ThemeDetailsPageFragment.IS_ESG, isESG);
                themeDetailsPageFragment.setArguments(bundle);
                return themeDetailsPageFragment;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            UiComponentThemeDetailsPageBinding inflate = UiComponentThemeDetailsPageBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            Bundle arguments = getArguments();
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding = null;
            final String string = arguments != null ? arguments.getString("THEME_ID") : null;
            if (string == null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.themeID = string;
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding2 = this.binding;
            if (uiComponentThemeDetailsPageBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding2 = null;
            }
            uiComponentThemeDetailsPageBinding2.themeDetailsScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsPageFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i, int i2, int i3, int i4) {
                    ThemeDetailsActivity.ThemeDetailsPageFragment.onViewCreated$lambda$1$lambda$0(ThemeDetailsActivity.ThemeDetailsPageFragment.this, string, view2, i, i2, i3, i4);
                }
            });
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding3 = this.binding;
            if (uiComponentThemeDetailsPageBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding3 = null;
            }
            TagView tagView = uiComponentThemeDetailsPageBinding3.badge;
            tagView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]));
            tagView.setStyle(TagView.Style.Esg.INSTANCE);
            Intrinsics.checkNotNull(tagView);
            TagView tagView2 = tagView;
            Bundle arguments2 = getArguments();
            tagView2.setVisibility(arguments2 != null ? arguments2.getBoolean(IS_ESG) : false ? 0 : 8);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding4 = this.binding;
            if (uiComponentThemeDetailsPageBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding4 = null;
            }
            ImageView imageViewIllustration = uiComponentThemeDetailsPageBinding4.imageViewIllustration;
            Intrinsics.checkNotNullExpressionValue(imageViewIllustration, "imageViewIllustration");
            Integer themeIllustration = getMThemeDetailsViewModel().getThemeIllustration(string);
            isNotAttached.setImageResourceAndHideIfEmpty(imageViewIllustration, themeIllustration != null ? themeIllustration.intValue() : 0);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding5 = this.binding;
            if (uiComponentThemeDetailsPageBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding5 = null;
            }
            uiComponentThemeDetailsPageBinding5.textViewThemeTitle.setText(getMThemeDetailsViewModel().getThemeTitle(string));
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding6 = this.binding;
            if (uiComponentThemeDetailsPageBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding6 = null;
            }
            MarkdownView.setText$default(uiComponentThemeDetailsPageBinding6.markdownThemeTopics, getMThemeDetailsViewModel().getThemeTopics(string), null, null, 6, null);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding7 = this.binding;
            if (uiComponentThemeDetailsPageBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding7 = null;
            }
            uiComponentThemeDetailsPageBinding7.textViewThemeDetailsTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17363getThematicsDetailsTitleJxLJQgU(), new MfSParam[0]));
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding8 = this.binding;
            if (uiComponentThemeDetailsPageBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding8 = null;
            }
            MarkdownView.setText$default(uiComponentThemeDetailsPageBinding8.markdownThemeDetails, getMThemeDetailsViewModel().getThemeShortDescription(string), null, null, 6, null);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding9 = this.binding;
            if (uiComponentThemeDetailsPageBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding9 = null;
            }
            final LinkSimple linkSimple = uiComponentThemeDetailsPageBinding9.ctaLearnMore;
            linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17357getThematicsActionsLearnMoreJxLJQgU(), new MfSParam[0]));
            Intrinsics.checkNotNull(linkSimple);
            linkSimple.setVisibility(0);
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsPageFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ThemeDetailsActivity.ThemeDetailsPageFragment.onViewCreated$lambda$7$lambda$6(LinkSimple.this, this, string, view2);
                }
            });
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding10 = this.binding;
            if (uiComponentThemeDetailsPageBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding10 = null;
            }
            uiComponentThemeDetailsPageBinding10.textViewPastPerformanceSectionTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17464getThematicsPastPerformancesTitleJxLJQgU(), new MfSParam[0]));
            ThemeDetailsViewModel.ThemePerformance themePerformance = getMThemeDetailsViewModel().getThemePerformance(string, 1);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding11 = this.binding;
            if (uiComponentThemeDetailsPageBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentThemeDetailsPageBinding11 = null;
            }
            uiComponentThemeDetailsPageBinding11.thematicsPastPerformanceYears1.setupComponent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17457getThematicsPastPerformancesPeriodYear1JxLJQgU(), new MfSParam[0]), themePerformance.getReturnPercentage(), themePerformance.getMsciReturnLabel(), themePerformance.getRiskPercentage(), themePerformance.getMsciRiskLabel());
            ThemeDetailsViewModel.ThemePerformance themePerformance2 = getMThemeDetailsViewModel().getThemePerformance(string, 3);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding12 = this.binding;
            if (uiComponentThemeDetailsPageBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentThemeDetailsPageBinding = uiComponentThemeDetailsPageBinding12;
            }
            uiComponentThemeDetailsPageBinding.thematicsPastPerformanceYears3.setupComponent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17460getThematicsPastPerformancesPeriodYear3JxLJQgU(), new MfSParam[0]), themePerformance2.getReturnPercentage(), themePerformance2.getMsciReturnLabel(), themePerformance2.getRiskPercentage(), themePerformance2.getMsciRiskLabel());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$1$lambda$0(ThemeDetailsPageFragment themeDetailsPageFragment, String str, View view, int i, int i2, int i3, int i4) {
            FadingToolbar fadingToolbar;
            FragmentActivity activity = themeDetailsPageFragment.getActivity();
            if (activity != null && (fadingToolbar = (FadingToolbar) activity.findViewById(R.id.fadingToolbar)) != null) {
                fadingToolbar.setVerticalScroll(i2);
            }
            themeDetailsPageFragment.getMThemeDetailsViewModel().setScrollPosition(str, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewCreated$lambda$7$lambda$6(LinkSimple linkSimple, ThemeDetailsPageFragment themeDetailsPageFragment, String str, View view) {
            Context context = linkSimple.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding = null;
            BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17362getThematicsDetailsLearnMoreTitleJxLJQgU(), new MfSParam[0])).setText(themeDetailsPageFragment.getMThemeDetailsViewModel().getThemeDescription(str));
            final BottomSheetFullscreenDialog customView$default = BottomSheetFullscreenDialog.setCustomView$default(new BottomSheetFullscreenDialog(), text, false, 2, null);
            customView$default.setSkipCollapsed(true);
            text.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, Integer.valueOf(R.dimen.CommonMargin16), new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.ThemeDetailsActivity$ThemeDetailsPageFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetFullscreenDialog.this.dismiss();
                }
            });
            FragmentManager childFragmentManager = themeDetailsPageFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding2 = themeDetailsPageFragment.binding;
            if (uiComponentThemeDetailsPageBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentThemeDetailsPageBinding = uiComponentThemeDetailsPageBinding2;
            }
            customView$default.show(childFragmentManager, uiComponentThemeDetailsPageBinding.getRoot());
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            FadingToolbar fadingToolbar;
            super.onResume();
            ThemeDetailsViewModel mThemeDetailsViewModel = getMThemeDetailsViewModel();
            String str = this.themeID;
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("themeID");
                str = null;
            }
            int scrollPosition = mThemeDetailsViewModel.getScrollPosition(str);
            UiComponentThemeDetailsPageBinding uiComponentThemeDetailsPageBinding2 = this.binding;
            if (uiComponentThemeDetailsPageBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentThemeDetailsPageBinding = uiComponentThemeDetailsPageBinding2;
            }
            uiComponentThemeDetailsPageBinding.themeDetailsScrollView.setScrollY(scrollPosition);
            FragmentActivity activity = getActivity();
            if (activity == null || (fadingToolbar = (FadingToolbar) activity.findViewById(R.id.fadingToolbar)) == null) {
                return;
            }
            fadingToolbar.setVerticalScroll(scrollPosition);
        }
    }
}
