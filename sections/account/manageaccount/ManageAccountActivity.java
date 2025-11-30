package com.moneyfarm.sections.account.manageaccount;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenManageAccountBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.sections.account.manageaccount.ManageAccountActivity;
import com.moneyfarm.sections.account.manageaccount.ManageAccountViewModel;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InfoBoxEntry;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ManageAccountActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ManageAccountFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ManageAccountActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ManageAccountActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) ManageAccountActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, ManageAccountFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: ManageAccountActivity.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountActivity$ManageAccountFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mVM", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel;", "getMVM", "()Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel;", "mVM$delegate", "Lkotlin/Lazy;", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "binding", "Lcom/moneyfarm/databinding/ScreenManageAccountBinding;", "mEntriesObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ManageAccountFragment extends MfAbsFragment {
        private ScreenManageAccountBinding binding;
        private final ContactUsBottomSheet mContactUsBottomSheet;
        private final Observer<List<ManageAccountViewModel.Entry>> mEntriesObserver;

        /* renamed from: mVM$delegate, reason: from kotlin metadata */
        private final Lazy mVM;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public ManageAccountFragment() {
            final ManageAccountFragment manageAccountFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.manageaccount.ManageAccountActivity$ManageAccountFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mVM = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ManageAccountViewModel>() { // from class: com.moneyfarm.sections.account.manageaccount.ManageAccountActivity$ManageAccountFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.account.manageaccount.ManageAccountViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final ManageAccountViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ManageAccountViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.mContactUsBottomSheet = new ContactUsBottomSheet(null, 1, null);
            this.mEntriesObserver = new Observer() { // from class: com.moneyfarm.sections.account.manageaccount.ManageAccountActivity$ManageAccountFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ManageAccountActivity.ManageAccountFragment.mEntriesObserver$lambda$3(ManageAccountActivity.ManageAccountFragment.this, (List) obj);
                }
            };
        }

        /* compiled from: ManageAccountActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountActivity$ManageAccountFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountActivity$ManageAccountFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ManageAccountFragment newInstance() {
                ManageAccountFragment manageAccountFragment = new ManageAccountFragment();
                manageAccountFragment.setArguments(new Bundle());
                return manageAccountFragment;
            }
        }

        private final ManageAccountViewModel getMVM() {
            return (ManageAccountViewModel) this.mVM.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mEntriesObserver$lambda$3(ManageAccountFragment manageAccountFragment, List entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            ScreenManageAccountBinding screenManageAccountBinding = manageAccountFragment.binding;
            if (screenManageAccountBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenManageAccountBinding = null;
            }
            LinearLayout linearLayout = screenManageAccountBinding.manageAccountEntries;
            linearLayout.removeAllViews();
            Iterator it = entries.iterator();
            while (it.hasNext()) {
                ManageAccountViewModel.Entry entry = (ManageAccountViewModel.Entry) it.next();
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InfoBoxEntry infoBoxEntry = new InfoBoxEntry(context, null, 0, 6, null);
                InfoBoxEntry.setLabel$default(infoBoxEntry, entry.getLabel(), false, 2, null);
                infoBoxEntry.setValue(entry.getValue());
                linearLayout.addView(infoBoxEntry);
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountManageAccount;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenManageAccountBinding inflate = ScreenManageAccountBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenManageAccountBinding screenManageAccountBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, getMVM().getManageAccountTitle(), false, 2, null);
            ScreenManageAccountBinding screenManageAccountBinding2 = this.binding;
            if (screenManageAccountBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenManageAccountBinding2 = null;
            }
            screenManageAccountBinding2.manageAccountHeader.setText(getMVM().getManageAccountHeaderTitle());
            ScreenManageAccountBinding screenManageAccountBinding3 = this.binding;
            if (screenManageAccountBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenManageAccountBinding3 = null;
            }
            final ButtonSimple buttonSimple = screenManageAccountBinding3.manageAccountCTAEdit;
            buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple, getMVM().getManageAccountCTAEditLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.manageaccount.ManageAccountActivity$ManageAccountFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageAccountActivity.ManageAccountFragment.onCreateView$lambda$6$lambda$5(ManageAccountActivity.ManageAccountFragment.this, buttonSimple, view);
                }
            });
            ScreenManageAccountBinding screenManageAccountBinding4 = this.binding;
            if (screenManageAccountBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenManageAccountBinding = screenManageAccountBinding4;
            }
            final LinkSimple linkSimple = screenManageAccountBinding.manageAccountCTADelete;
            linkSimple.setStyle(LinkStyle.NormalNegative);
            linkSimple.setText(getMVM().getManageAccountCTADeleteLabel());
            linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.manageaccount.ManageAccountActivity$ManageAccountFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageAccountActivity.ManageAccountFragment.onCreateView$lambda$9$lambda$8(ManageAccountActivity.ManageAccountFragment.this, linkSimple, view);
                }
            });
            return onInflateView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$6$lambda$5(ManageAccountFragment manageAccountFragment, ButtonSimple buttonSimple, View view) {
            ContactUsBottomSheet contactUsBottomSheet = manageAccountFragment.mContactUsBottomSheet;
            Context context = buttonSimple.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentManager supportFragmentManager = manageAccountFragment.requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            ContactUsBottomSheet.show$default(contactUsBottomSheet, context, supportFragmentManager, ContactUsBottomSheet.Variant.AccountEdit, null, 8, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$9$lambda$8(ManageAccountFragment manageAccountFragment, LinkSimple linkSimple, View view) {
            ContactUsBottomSheet contactUsBottomSheet = manageAccountFragment.mContactUsBottomSheet;
            Context context = linkSimple.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentManager supportFragmentManager = manageAccountFragment.requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            ContactUsBottomSheet.show$default(contactUsBottomSheet, context, supportFragmentManager, ContactUsBottomSheet.Variant.AccountDelete, null, 8, null);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMVM().getEntriesLiveData().observe(getViewLifecycleOwner(), this.mEntriesObserver);
            getMVM().fetchEntries();
        }
    }
}
