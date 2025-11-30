package com.moneyfarm.sections.contacts;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.webkit.Profile;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt;
import com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.isNotAttached;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: ContactUsBottomSheet.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u0001:\u0004%&'(B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010!\u001a\u00020\"J\u001c\u0010#\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010$\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "Lorg/koin/core/component/KoinComponent;", "holder", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "<init>", "(Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;)V", "mMenuItem", "Landroid/view/MenuItem;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "trackers$delegate", "show", "", "context", "Landroid/content/Context;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "variant", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Variant;", "bookACallReason", "", "bind", "menuItem", "handleMenuItem", "", "itemId", "", "setIcon", "withBadge", "Companion", "Holder", "Variant", "BottomSheetImpl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsBottomSheet implements KoinComponent {
    private static final String PARAM_HOLDER = "PARAM_HOLDER";

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;
    private final Holder holder;
    private MenuItem mMenuItem;

    /* renamed from: trackers$delegate, reason: from kotlin metadata */
    private final Lazy trackers;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ContactUsBottomSheet() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContactUsBottomSheet(Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.holder = holder;
        final ContactUsBottomSheet contactUsBottomSheet = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode defaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.trackers = LazyKt.lazy(defaultLazyMode2, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = objArr2;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(Trackers.class), qualifier2, function0);
            }
        });
    }

    public /* synthetic */ ContactUsBottomSheet(Holder holder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Holder.Generic : holder);
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Generic", "AdviceCentre", "ApplicationCreation", "ApplyPromo", "Dashboard", "Disinvestment", "Explore", "LifeInsurance", "Pension", "ProductDetail", "ProductList", "UpgradeWealthTier", "WizardPfPreview", "mapTo", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Holder;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Holder {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Holder[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String key;
        public static final Holder Generic = new Holder("Generic", 0, BookACallContext.KEY_GENERIC);
        public static final Holder AdviceCentre = new Holder("AdviceCentre", 1, BookACallContext.KEY_ADVICE_CENTRE);
        public static final Holder ApplicationCreation = new Holder("ApplicationCreation", 2, BookACallContext.KEY_APPLICATION_CREATION);
        public static final Holder ApplyPromo = new Holder("ApplyPromo", 3, BookACallContext.KEY_APPLY_PROMO);
        public static final Holder Dashboard = new Holder("Dashboard", 4, BookACallContext.KEY_DASHBOARD);
        public static final Holder Disinvestment = new Holder("Disinvestment", 5, "disinvestment");
        public static final Holder Explore = new Holder("Explore", 6, BookACallContext.KEY_EXPLORE);
        public static final Holder LifeInsurance = new Holder("LifeInsurance", 7, "life-insurance");
        public static final Holder Pension = new Holder("Pension", 8, BookACallContext.KEY_PENSION);
        public static final Holder ProductDetail = new Holder("ProductDetail", 9, BookACallContext.KEY_PRODUCT_DETAILS);
        public static final Holder ProductList = new Holder("ProductList", 10, BookACallContext.KEY_PRODUCT_LIST);
        public static final Holder UpgradeWealthTier = new Holder("UpgradeWealthTier", 11, BookACallContext.KEY_UPGRADE_WEALTH_TIER);
        public static final Holder WizardPfPreview = new Holder("WizardPfPreview", 12, BookACallContext.KEY_WIZARD_PF_PREVIEW);

        /* compiled from: ContactUsBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Holder.values().length];
                try {
                    iArr[Holder.Generic.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Holder.AdviceCentre.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Holder.ApplicationCreation.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Holder.ApplyPromo.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Holder.Dashboard.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Holder.Disinvestment.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Holder.Explore.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Holder.LifeInsurance.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Holder.Pension.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Holder.ProductDetail.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Holder.ProductList.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Holder.UpgradeWealthTier.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Holder.WizardPfPreview.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Holder[] $values() {
            return new Holder[]{Generic, AdviceCentre, ApplicationCreation, ApplyPromo, Dashboard, Disinvestment, Explore, LifeInsurance, Pension, ProductDetail, ProductList, UpgradeWealthTier, WizardPfPreview};
        }

        public static EnumEntries<Holder> getEntries() {
            return $ENTRIES;
        }

        public static Holder valueOf(String str) {
            return (Holder) Enum.valueOf(Holder.class, str);
        }

        public static Holder[] values() {
            return (Holder[]) $VALUES.clone();
        }

        private Holder(String str, int i, String str2) {
            this.key = str2;
        }

        public final String getKey() {
            return this.key;
        }

        static {
            Holder[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
        }

        public final ContactUsViewModel.Holder mapTo() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return ContactUsViewModel.Holder.Generic;
                case 2:
                    return ContactUsViewModel.Holder.AdviceCentre;
                case 3:
                    return ContactUsViewModel.Holder.ApplicationCreation;
                case 4:
                    return ContactUsViewModel.Holder.ApplyPromo;
                case 5:
                    return ContactUsViewModel.Holder.Dashboard;
                case 6:
                    return ContactUsViewModel.Holder.Disinvestment;
                case 7:
                    return ContactUsViewModel.Holder.Explore;
                case 8:
                    return ContactUsViewModel.Holder.LifeInsurance;
                case 9:
                    return ContactUsViewModel.Holder.Pension;
                case 10:
                    return ContactUsViewModel.Holder.ProductDetail;
                case 11:
                    return ContactUsViewModel.Holder.ProductList;
                case 12:
                    return ContactUsViewModel.Holder.UpgradeWealthTier;
                case 13:
                    return ContactUsViewModel.Holder.WizardPfPreview;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* compiled from: ContactUsBottomSheet.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder$Companion;", "", "<init>", "()V", "mapFromKey", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "key", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Holder mapFromKey(String key) {
                Object obj;
                Iterator<E> it = Holder.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Holder) obj).getKey(), key)) {
                        break;
                    }
                }
                Holder holder = (Holder) obj;
                return holder == null ? Holder.Generic : holder;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Variant;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "AccountEdit", "AccountDelete", "mapTo", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Variant;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Variant {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Variant[] $VALUES;
        public static final Variant Default = new Variant(Profile.DEFAULT_PROFILE_NAME, 0);
        public static final Variant AccountEdit = new Variant("AccountEdit", 1);
        public static final Variant AccountDelete = new Variant("AccountDelete", 2);

        /* compiled from: ContactUsBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Variant.values().length];
                try {
                    iArr[Variant.Default.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Variant.AccountEdit.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Variant.AccountDelete.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Variant[] $values() {
            return new Variant[]{Default, AccountEdit, AccountDelete};
        }

        public static EnumEntries<Variant> getEntries() {
            return $ENTRIES;
        }

        public static Variant valueOf(String str) {
            return (Variant) Enum.valueOf(Variant.class, str);
        }

        public static Variant[] values() {
            return (Variant[]) $VALUES.clone();
        }

        private Variant(String str, int i) {
        }

        static {
            Variant[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final ContactUsViewModel.Variant mapTo() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return ContactUsViewModel.Variant.Default;
            }
            if (i == 2) {
                return ContactUsViewModel.Variant.AccountEdit;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return ContactUsViewModel.Variant.AccountDelete;
        }
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    private final Trackers getTrackers() {
        return (Trackers) this.trackers.getValue();
    }

    public static /* synthetic */ void show$default(ContactUsBottomSheet contactUsBottomSheet, Context context, FragmentManager fragmentManager, Variant variant, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        contactUsBottomSheet.show(context, fragmentManager, variant, str);
    }

    public final void show(Context context, FragmentManager fragmentManager, Variant variant, String bookACallReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(variant, "variant");
        BottomSheetImpl bottomSheetImpl = new BottomSheetImpl();
        bottomSheetImpl.setArguments(BundleKt.bundleOf(TuplesKt.to(PARAM_HOLDER, Integer.valueOf(this.holder.mapTo().ordinal()))));
        bottomSheetImpl.setVariant(variant);
        bottomSheetImpl.setBookACallReason(bookACallReason);
        bottomSheetImpl.show(fragmentManager, bottomSheetImpl.getContentView(context));
    }

    public final void bind(Context context, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (menuItem != null) {
            menuItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]));
            setIcon(menuItem, context, false);
        } else {
            menuItem = null;
        }
        this.mMenuItem = menuItem;
    }

    public final boolean handleMenuItem(Context context, int itemId) {
        Intrinsics.checkNotNullParameter(context, "context");
        MenuItem menuItem = this.mMenuItem;
        Integer valueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (valueOf == null || valueOf.intValue() != itemId) {
            return false;
        }
        getTrackers().trackEvent(new TrackableEvent.ContactUs(null, 1, null));
        AppRouter.navigateTo$default(getAppRouter(), context, new AppRoute.ModalRouteContactUs(this.holder, this, null, false, 12, null), false, 4, null);
        return true;
    }

    private final void setIcon(MenuItem menuItem, Context context, boolean z) {
        menuItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) HugeIcons.INSTANCE.getIcon("customer-support"), context, 0, 0, z, (Integer) null, false, 54, (Object) null));
    }

    /* compiled from: ContactUsBottomSheet.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010\u0013J\b\u0010#\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0002J\u0016\u0010*\u001a\u00020\u00192\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$BottomSheetImpl;", "Lcom/moneyfarm/dialogs/BottomSheetWrapContentDialog;", "<init>", "()V", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "mContactUsViewModel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "getMContactUsViewModel", "()Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "mContactUsViewModel$delegate", "Lkotlin/Lazy;", "mVMPhoneAppointment", "Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "getMVMPhoneAppointment", "()Lcom/moneyfarm/sections/contacts/phoneAppointment/VMPhoneAppointment;", "mVMPhoneAppointment$delegate", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "getContentView", "context", "Landroid/content/Context;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "setVariant", "variant", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Variant;", "setBookACallReason", "bookACallReason", "showChatUnavailable", "onChatSelected", "openChat", "onEditRequest", "appointment", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "onDeleteRequest", "onDeleteResult", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class BottomSheetImpl extends BottomSheetWrapContentDialog {
        public static final int $stable = 8;
        private final ActivityResultLauncher<String> activityResultLauncher;
        private ComposeView composeView;

        /* renamed from: mContactUsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mContactUsViewModel = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContactUsViewModel mContactUsViewModel_delegate$lambda$1;
                mContactUsViewModel_delegate$lambda$1 = ContactUsBottomSheet.BottomSheetImpl.mContactUsViewModel_delegate$lambda$1(ContactUsBottomSheet.BottomSheetImpl.this);
                return mContactUsViewModel_delegate$lambda$1;
            }
        });

        /* renamed from: mVMPhoneAppointment$delegate, reason: from kotlin metadata */
        private final Lazy mVMPhoneAppointment = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VMPhoneAppointment mVMPhoneAppointment_delegate$lambda$4;
                mVMPhoneAppointment_delegate$lambda$4 = ContactUsBottomSheet.BottomSheetImpl.mVMPhoneAppointment_delegate$lambda$4(ContactUsBottomSheet.BottomSheetImpl.this);
                return mVMPhoneAppointment_delegate$lambda$4;
            }
        });

        public BottomSheetImpl() {
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda2
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    ContactUsBottomSheet.BottomSheetImpl.activityResultLauncher$lambda$5(ContactUsBottomSheet.BottomSheetImpl.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.activityResultLauncher = registerForActivityResult;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ContactUsViewModel getMContactUsViewModel() {
            return (ContactUsViewModel) this.mContactUsViewModel.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ContactUsViewModel mContactUsViewModel_delegate$lambda$1(final BottomSheetImpl bottomSheetImpl) {
            return (ContactUsViewModel) AndroidKoinScopeExtKt.getKoinScope(bottomSheetImpl).get(Reflection.getOrCreateKotlinClass(ContactUsViewModel.class), null, new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder mContactUsViewModel_delegate$lambda$1$lambda$0;
                    mContactUsViewModel_delegate$lambda$1$lambda$0 = ContactUsBottomSheet.BottomSheetImpl.mContactUsViewModel_delegate$lambda$1$lambda$0(ContactUsBottomSheet.BottomSheetImpl.this);
                    return mContactUsViewModel_delegate$lambda$1$lambda$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder mContactUsViewModel_delegate$lambda$1$lambda$0(BottomSheetImpl bottomSheetImpl) {
            return ParametersHolderKt.parametersOf(true, ContactUsViewModel.Holder.getEntries().get(bottomSheetImpl.requireArguments().getInt(ContactUsBottomSheet.PARAM_HOLDER)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VMPhoneAppointment getMVMPhoneAppointment() {
            return (VMPhoneAppointment) this.mVMPhoneAppointment.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VMPhoneAppointment mVMPhoneAppointment_delegate$lambda$4(final BottomSheetImpl bottomSheetImpl) {
            final String bookACallCategory = bottomSheetImpl.getMContactUsViewModel().getBookACallCategory();
            if (bookACallCategory == null) {
                return null;
            }
            return (VMPhoneAppointment) AndroidKoinScopeExtKt.getKoinScope(bottomSheetImpl).get(Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class), null, new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2;
                    mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2 = ContactUsBottomSheet.BottomSheetImpl.mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2(bookACallCategory, bottomSheetImpl);
                    return mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder mVMPhoneAppointment_delegate$lambda$4$lambda$3$lambda$2(String str, BottomSheetImpl bottomSheetImpl) {
            return ParametersHolderKt.parametersOf(BundleKt.bundleOf(TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_CATEGORY, str), TuplesKt.to(ContactUsBookCallActivity.EXTRA_APPOINTMENT_REASON, bottomSheetImpl.getMContactUsViewModel().getMBookACallReason())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void activityResultLauncher$lambda$5(BottomSheetImpl bottomSheetImpl, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            Context requireContext = bottomSheetImpl.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            ContactUsUtilsKt.onActivityResult(requireContext, isGranted.booleanValue(), new ContactUsBottomSheet$BottomSheetImpl$activityResultLauncher$1$1(bottomSheetImpl));
        }

        public final ComposeView getContentView(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(594452261, true, new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit contentView$lambda$10$lambda$9$lambda$8;
                    contentView$lambda$10$lambda$9$lambda$8 = ContactUsBottomSheet.BottomSheetImpl.getContentView$lambda$10$lambda$9$lambda$8(ContactUsBottomSheet.BottomSheetImpl.this, (Composer) obj, ((Integer) obj2).intValue());
                    return contentView$lambda$10$lambda$9$lambda$8;
                }
            }));
            this.composeView = composeView;
            return composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getContentView$lambda$10$lambda$9$lambda$8(BottomSheetImpl bottomSheetImpl, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C179@7500L16,180@7568L15,181@7631L17,175@7230L440:ContactUsBottomSheet.kt#9rlwb6");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(594452261, i, -1, "com.moneyfarm.sections.contacts.ContactUsBottomSheet.BottomSheetImpl.getContentView.<anonymous>.<anonymous>.<anonymous> (ContactUsBottomSheet.kt:175)");
                }
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                UiState uiState = (UiState) SnapshotStateKt.collectAsState(bottomSheetImpl.getMContactUsViewModel().getUiStateFlow(), null, composer, 0, 1).getValue();
                ComposerKt.sourceInformationMarkerStart(composer, 37983988, "CC(remember):ContactUsBottomSheet.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(bottomSheetImpl);
                ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$1$1 rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$1$1(bottomSheetImpl);
                    composer.updateRememberedValue(rememberedValue);
                }
                KFunction kFunction = (KFunction) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 37986006, "CC(remember):ContactUsBottomSheet.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(bottomSheetImpl);
                ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new ContactUsBottomSheet$BottomSheetImpl$getContentView$1$1$1$2$1(bottomSheetImpl);
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ContactUsContentKt.ContactUsContent(uiState, (Function1) kFunction, (Function1) ((KFunction) rememberedValue2), m1222paddingVpY3zN4, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ContactUsBottomSheet$BottomSheetImpl$onViewCreated$1(this, view, null), 3, null);
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2(this, view, null), 3, null);
            VMPhoneAppointment mVMPhoneAppointment = getMVMPhoneAppointment();
            if (mVMPhoneAppointment != null) {
                LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new ContactUsBottomSheet$BottomSheetImpl$onViewCreated$3$1(this, mVMPhoneAppointment, null), 3, null);
            }
            getMContactUsViewModel().onBottomSheetShow();
        }

        public final void setVariant(Variant variant) {
            Intrinsics.checkNotNullParameter(variant, "variant");
            getMContactUsViewModel().setVariant(variant.mapTo());
        }

        public final void setBookACallReason(String bookACallReason) {
            getMContactUsViewModel().setBookACallReason(bookACallReason);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showChatUnavailable() {
            ComposeView composeView = this.composeView;
            if (composeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("composeView");
                composeView = null;
            }
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            ContactUsUtilsKt.showChatUnavailable(context, childFragmentManager, getMContactUsViewModel().getChatUnavailableTitle(), getMContactUsViewModel().getChatUnavailableMessage(), getMContactUsViewModel().getChatUnavailableCtaClose());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onChatSelected() {
            if (Build.VERSION.SDK_INT >= 33) {
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                if (companion.canPostNotifications(requireContext)) {
                    openChat();
                    return;
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    PermissionUtils.INSTANCE.requestPermissionPostNotifications(activity, this.activityResultLauncher);
                    return;
                } else {
                    openChat();
                    return;
                }
            }
            openChat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void openChat() {
            getMContactUsViewModel().setLoading(true);
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ContactUsBottomSheet$BottomSheetImpl$openChat$1(this, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onEditRequest(AppointmentEntity appointment) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            PhoneAppointmentUtilsKt.onEditAppointmentRequest(requireContext, appointment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onDeleteRequest(AppointmentEntity appointment) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            BottomSheetImpl bottomSheetImpl = this;
            VMPhoneAppointment mVMPhoneAppointment = getMVMPhoneAppointment();
            PhoneAppointmentUtilsKt.onDeleteAppointmentRequest(requireContext, appointment, bottomSheetImpl, mVMPhoneAppointment != null ? new ContactUsBottomSheet$BottomSheetImpl$onDeleteRequest$1$1(mVMPhoneAppointment) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onDeleteResult(LiveDataResult<Unit> result) {
            if (result instanceof LiveDataResult.Loading) {
                getMContactUsViewModel().setLoading(((LiveDataResult.Loading) result).getLoading());
                return;
            }
            if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
                getMContactUsViewModel().setLoading(false);
                MfAlertUtils.INSTANCE.showError(getContext(), MfErrorEntity.EmptyError.INSTANCE);
            } else {
                if (!(result instanceof LiveDataResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                getMContactUsViewModel().setLoading(false);
                Context context = getContext();
                if (context != null) {
                    getMContactUsViewModel().setup(context);
                }
            }
        }
    }
}
