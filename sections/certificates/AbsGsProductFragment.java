package com.moneyfarm.sections.certificates;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.R;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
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

/* compiled from: AbsGsProductFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "<init>", "()V", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "showNavigationIcon", "getShowNavigationIcon", "sharedViewModel", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel;", "getSharedViewModel", "()Lcom/moneyfarm/sections/certificates/GsProductShareViewModel;", "sharedViewModel$delegate", "Lkotlin/Lazy;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsGsProductFragment extends AbsNavigationFlowFragment<GsRoute> {
    public static final int $stable = 8;

    /* renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedViewModel;
    private final ContactUsBottomSheet mContactUsBottomSheet = new ContactUsBottomSheet(null, 1, null);
    private final boolean showNavigationIcon = true;

    public abstract boolean getShowContactUsIcon();

    public AbsGsProductFragment() {
        final AbsGsProductFragment absGsProductFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.moneyfarm.sections.certificates.AbsGsProductFragment$special$$inlined$activityViewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                return Fragment.this.requireActivity();
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.sharedViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<GsProductShareViewModel>() { // from class: com.moneyfarm.sections.certificates.AbsGsProductFragment$special$$inlined$activityViewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.certificates.GsProductShareViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final GsProductShareViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(GsProductShareViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    public boolean getShowNavigationIcon() {
        return this.showNavigationIcon;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final GsProductShareViewModel getSharedViewModel() {
        return (GsProductShareViewModel) this.sharedViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.getMenu().clear();
            if (getShowContactUsIcon()) {
                navigationFlowToolbar.inflateMenu(R.menu.talk_to_us_menu);
                ContactUsBottomSheet contactUsBottomSheet = this.mContactUsBottomSheet;
                Context context = navigationFlowToolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                contactUsBottomSheet.bind(context, navigationFlowToolbar.getMenu().findItem(R.id.action_talk_to_us));
                navigationFlowToolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.certificates.AbsGsProductFragment$$ExternalSyntheticLambda0
                    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        boolean onViewCreated$lambda$1$lambda$0;
                        onViewCreated$lambda$1$lambda$0 = AbsGsProductFragment.onViewCreated$lambda$1$lambda$0(AbsGsProductFragment.this, navigationFlowToolbar, menuItem);
                        return onViewCreated$lambda$1$lambda$0;
                    }
                });
            }
            if (getShowNavigationIcon()) {
                return;
            }
            navigationFlowToolbar.setNavigationIcon((Drawable) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1$lambda$0(AbsGsProductFragment absGsProductFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = absGsProductFragment.mContactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }
}
