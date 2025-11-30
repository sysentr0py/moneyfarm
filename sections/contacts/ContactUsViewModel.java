package com.moneyfarm.sections.contacts;

import android.content.Context;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.webkit.Profile;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.data.p002enum.TalkToUsMode;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.UiState;
import com.moneyfarm.sections.contacts.models.AppointmentRecapCardUiState;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt;
import com.moneyfarm.ui.models.ImageModel;
import com.onfido.android.sdk.capture.utils.StringExtensionsKt;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: ContactUsViewModel.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0006]^_`abB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u00170\u00162\u001c\b\u0002\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\u001cH\u0002J\u000e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0011J\u0010\u0010?\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010\u0013J\b\u0010A\u001a\u0004\u0018\u00010\u0013J\u000e\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020DJ\u001a\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0F092\u0006\u0010C\u001a\u00020DJ\u0006\u0010G\u001a\u00020=J\u0006\u0010H\u001a\u00020=J\u000e\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020\u000bJ\u001a\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00162\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\"\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00162\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010M\u001a\u00020\u0013H\u0002J^\u0010N\u001a\u0002002\u0006\u0010O\u001a\u00020P2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010R2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010T2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010V2\u001c\b\u0002\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\u001cH\u0002J\u0010\u0010W\u001a\u00020=2\b\u0010X\u001a\u0004\u0018\u00010\u0013J\b\u0010Y\u001a\u0004\u0018\u00010\u0013J\f\u0010Z\u001a\u00020[*\u00020\\H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0011\u0010*\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0011\u0010,\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020002¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020709¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006c"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel;", "Landroidx/lifecycle/ViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appointmentRepository", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "sfMessagingManager", "Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "bottomSheetContent", "", "holder", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Holder;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/AppointmentRepository;Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;ZLcom/moneyfarm/sections/contacts/ContactUsViewModel$Holder;)V", "mVariant", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Variant;", "mBookACallReason", "", "mBookACallForcedCategory", "mEntries", "", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$SortedEntry;", "getMEntries", "()Ljava/util/List;", "sortExistingAppointments", "existingAppointments", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "entriesCount", "", "getEntriesCount", "()I", "title", "getTitle$annotations", "()V", "getTitle", "()Ljava/lang/String;", "chatUnavailableTitle", "getChatUnavailableTitle", "chatUnavailableMessage", "getChatUnavailableMessage", "chatUnavailableCtaClose", "getChatUnavailableCtaClose", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/contacts/UiState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_entryClickFlow", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "entryClickFlow", "Lkotlinx/coroutines/flow/Flow;", "getEntryClickFlow", "()Lkotlinx/coroutines/flow/Flow;", "setVariant", "", "variant", "setBookACallReason", "bookACallReason", "getBookACallReason", "setup", "context", "Landroid/content/Context;", "openChat", "Lkotlin/Result;", "onBottomSheetShow", "onMenuItemClick", "setLoading", "loading", "avatarImageUrls", "privateConsultantImageUrl", "consultantId", "getUiState", "state", "Lcom/moneyfarm/sections/contacts/UiState$State;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "consultantPackageLevel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;", "consultant", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "forceBookACallCategory", "category", "getBookACallCategory", "toStateModel", "Lcom/moneyfarm/sections/contacts/models/CallType;", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;", "Holder", "Variant", "SortedEntry", "Consultant", "ConsultantPackageLevel", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<Entry> _entryClickFlow;
    private final MutableStateFlow<UiState> _uiStateFlow;
    private final AppointmentRepository appointmentRepository;
    private final boolean bottomSheetContent;
    private final Flow<Entry> entryClickFlow;
    private final Holder holder;
    private String mBookACallForcedCategory;
    private String mBookACallReason;
    private Variant mVariant;
    private final SalesForceMessagingManager sfMessagingManager;
    private final Trackers trackers;
    private final StateFlow<UiState> uiStateFlow;
    private final UserDataSource userDataSource;

    /* compiled from: ContactUsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
            try {
                iArr[Variant.Wizard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SortedEntry.values().length];
            try {
                iArr2[SortedEntry.BookCall.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SortedEntry.BookGroupSession.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SortedEntry.Chat.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SortedEntry.Email.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SortedEntry.FAQs.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SortedEntry.Phone.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AppointmentCommons.Type.values().length];
            try {
                iArr3[AppointmentCommons.Type.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[AppointmentCommons.Type.Unknown.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[AppointmentCommons.Type.Video.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public ContactUsViewModel(UserDataSource userDataSource, AppointmentRepository appointmentRepository, SalesForceMessagingManager sfMessagingManager, Trackers trackers, boolean z, Holder holder) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(appointmentRepository, "appointmentRepository");
        Intrinsics.checkNotNullParameter(sfMessagingManager, "sfMessagingManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.userDataSource = userDataSource;
        this.appointmentRepository = appointmentRepository;
        this.sfMessagingManager = sfMessagingManager;
        this.trackers = trackers;
        this.bottomSheetContent = z;
        this.holder = holder;
        this.mVariant = Variant.Default;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(getUiState$default(this, UiState.State.Idle.INSTANCE, null, null, null, null, null, 62, null));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        Channel<Entry> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this._entryClickFlow = Channel$default;
        this.entryClickFlow = FlowKt.receiveAsFlow(Channel$default);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Holder;", "", "<init>", "(Ljava/lang/String;I)V", "Generic", "AdviceCentre", "ApplicationCreation", "ApplyPromo", "Dashboard", "Disinvestment", "Explore", "LifeInsurance", "Pension", "ProductDetail", "ProductList", "UpgradeWealthTier", "WizardPfPreview", "mapTo", "Lcom/moneyfarm/core/facilities/featureproviding/Feature$BookACall$Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Holder {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Holder[] $VALUES;
        public static final Holder Generic = new Holder("Generic", 0);
        public static final Holder AdviceCentre = new Holder("AdviceCentre", 1);
        public static final Holder ApplicationCreation = new Holder("ApplicationCreation", 2);
        public static final Holder ApplyPromo = new Holder("ApplyPromo", 3);
        public static final Holder Dashboard = new Holder("Dashboard", 4);
        public static final Holder Disinvestment = new Holder("Disinvestment", 5);
        public static final Holder Explore = new Holder("Explore", 6);
        public static final Holder LifeInsurance = new Holder("LifeInsurance", 7);
        public static final Holder Pension = new Holder("Pension", 8);
        public static final Holder ProductDetail = new Holder("ProductDetail", 9);
        public static final Holder ProductList = new Holder("ProductList", 10);
        public static final Holder UpgradeWealthTier = new Holder("UpgradeWealthTier", 11);
        public static final Holder WizardPfPreview = new Holder("WizardPfPreview", 12);

        /* compiled from: ContactUsViewModel.kt */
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

        private Holder(String str, int i) {
        }

        static {
            Holder[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final Feature.BookACall.Context mapTo() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return Feature.BookACall.Context.Generic.INSTANCE;
                case 2:
                    return Feature.BookACall.Context.AdviceCentre.INSTANCE;
                case 3:
                    return Feature.BookACall.Context.ApplicationCreation.INSTANCE;
                case 4:
                    return Feature.BookACall.Context.ApplyPromo.INSTANCE;
                case 5:
                    return Feature.BookACall.Context.Dashboard.INSTANCE;
                case 6:
                    return Feature.BookACall.Context.Disinvestment.INSTANCE;
                case 7:
                    return Feature.BookACall.Context.Explore.INSTANCE;
                case 8:
                    return Feature.BookACall.Context.LifeInsurance.INSTANCE;
                case 9:
                    return Feature.BookACall.Context.ProductDetails.INSTANCE;
                case 10:
                    return Feature.BookACall.Context.ProductDetails.INSTANCE;
                case 11:
                    return Feature.BookACall.Context.ProductList.INSTANCE;
                case 12:
                    return Feature.BookACall.Context.UpgradeWealthTier.INSTANCE;
                case 13:
                    return Feature.BookACall.Context.WizardPfPreview.INSTANCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Variant;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "AccountEdit", "AccountDelete", "Wizard", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Variant {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Variant[] $VALUES;
        public static final Variant Default = new Variant(Profile.DEFAULT_PROFILE_NAME, 0);
        public static final Variant AccountEdit = new Variant("AccountEdit", 1);
        public static final Variant AccountDelete = new Variant("AccountDelete", 2);
        public static final Variant Wizard = new Variant("Wizard", 3);

        private static final /* synthetic */ Variant[] $values() {
            return new Variant[]{Default, AccountEdit, AccountDelete, Wizard};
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$SortedEntry;", "", "<init>", "(Ljava/lang/String;I)V", "BookGroupSession", "BookCall", "Email", "Phone", "Chat", "FAQs", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SortedEntry {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SortedEntry[] $VALUES;
        public static final SortedEntry BookGroupSession = new SortedEntry("BookGroupSession", 0);
        public static final SortedEntry BookCall = new SortedEntry("BookCall", 1);
        public static final SortedEntry Email = new SortedEntry("Email", 2);
        public static final SortedEntry Phone = new SortedEntry("Phone", 3);
        public static final SortedEntry Chat = new SortedEntry("Chat", 4);
        public static final SortedEntry FAQs = new SortedEntry("FAQs", 5);

        private static final /* synthetic */ SortedEntry[] $values() {
            return new SortedEntry[]{BookGroupSession, BookCall, Email, Phone, Chat, FAQs};
        }

        public static EnumEntries<SortedEntry> getEntries() {
            return $ENTRIES;
        }

        public static SortedEntry valueOf(String str) {
            return (SortedEntry) Enum.valueOf(SortedEntry.class, str);
        }

        public static SortedEntry[] values() {
            return (SortedEntry[]) $VALUES.clone();
        }

        private SortedEntry(String str, int i) {
        }

        static {
            SortedEntry[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "", "Error", "NotAssigned", "Assigned", "AssignedHidden", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$Assigned;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$AssignedHidden;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$Error;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$NotAssigned;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Consultant {

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$Error;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements Consultant {
            public static final int $stable = 0;
            public static final Error INSTANCE = new Error();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 541899677;
            }

            public String toString() {
                return "Error";
            }

            private Error() {
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$NotAssigned;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NotAssigned implements Consultant {
            public static final int $stable = 0;
            public static final NotAssigned INSTANCE = new NotAssigned();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotAssigned)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 841170838;
            }

            public String toString() {
                return "NotAssigned";
            }

            private NotAssigned() {
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$Assigned;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "data", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/user/ConsultantEntity;)V", "getData", "()Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Assigned implements Consultant {
            public static final int $stable = 8;
            private final ConsultantEntity data;

            public static /* synthetic */ Assigned copy$default(Assigned assigned, ConsultantEntity consultantEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    consultantEntity = assigned.data;
                }
                return assigned.copy(consultantEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final ConsultantEntity getData() {
                return this.data;
            }

            public final Assigned copy(ConsultantEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Assigned(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Assigned) && Intrinsics.areEqual(this.data, ((Assigned) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Assigned(data=" + this.data + ")";
            }

            public Assigned(ConsultantEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final ConsultantEntity getData() {
                return this.data;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant$AssignedHidden;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Consultant;", "data", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/user/ConsultantEntity;)V", "getData", "()Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AssignedHidden implements Consultant {
            public static final int $stable = 8;
            private final ConsultantEntity data;

            public static /* synthetic */ AssignedHidden copy$default(AssignedHidden assignedHidden, ConsultantEntity consultantEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    consultantEntity = assignedHidden.data;
                }
                return assignedHidden.copy(consultantEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final ConsultantEntity getData() {
                return this.data;
            }

            public final AssignedHidden copy(ConsultantEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new AssignedHidden(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AssignedHidden) && Intrinsics.areEqual(this.data, ((AssignedHidden) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "AssignedHidden(data=" + this.data + ")";
            }

            public AssignedHidden(ConsultantEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final ConsultantEntity getData() {
                return this.data;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;", "", "<init>", "(Ljava/lang/String;I)V", "Core", "Premium", "Private", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ConsultantPackageLevel {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConsultantPackageLevel[] $VALUES;
        public static final ConsultantPackageLevel Core = new ConsultantPackageLevel("Core", 0);
        public static final ConsultantPackageLevel Premium = new ConsultantPackageLevel("Premium", 1);
        public static final ConsultantPackageLevel Private = new ConsultantPackageLevel("Private", 2);

        private static final /* synthetic */ ConsultantPackageLevel[] $values() {
            return new ConsultantPackageLevel[]{Core, Premium, Private};
        }

        public static EnumEntries<ConsultantPackageLevel> getEntries() {
            return $ENTRIES;
        }

        public static ConsultantPackageLevel valueOf(String str) {
            return (ConsultantPackageLevel) Enum.valueOf(ConsultantPackageLevel.class, str);
        }

        public static ConsultantPackageLevel[] values() {
            return (ConsultantPackageLevel[]) $VALUES.clone();
        }

        static {
            ConsultantPackageLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ConsultantPackageLevel(String str, int i) {
        }
    }

    /* compiled from: ContactUsViewModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019B7\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0007\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "ExistingAppointment", "BookCall", "BookGroupSession", "Chat", "Email", "FAQs", "Phone", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$BookCall;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$BookGroupSession;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Chat;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Email;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$ExistingAppointment;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$FAQs;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Phone;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Entry {
        public static final int $stable = 8;
        private final IconInterface icon;
        private final Function1<Entry, Unit> onClick;
        private final String subtitle;
        private final String title;

        public /* synthetic */ Entry(String str, String str2, IconInterface iconInterface, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, iconInterface, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Entry(String str, String str2, IconInterface iconInterface, Function1<? super Entry, Unit> function1) {
            this.title = str;
            this.subtitle = str2;
            this.icon = iconInterface;
            this.onClick = function1;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final Function1<Entry, Unit> getOnClick() {
            return this.onClick;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$ExistingAppointment;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "recapState", "Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "nextAppointment", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "<init>", "(Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;)V", "getRecapState", "()Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "getNextAppointment", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ExistingAppointment extends Entry {
            public static final int $stable = 8;
            private final AppointmentEntity nextAppointment;
            private final AppointmentRecapCardUiState recapState;

            public final AppointmentEntity getNextAppointment() {
                return this.nextAppointment;
            }

            public final AppointmentRecapCardUiState getRecapState() {
                return this.recapState;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExistingAppointment(AppointmentRecapCardUiState recapState, AppointmentEntity nextAppointment) {
                super("", "", HugeIcons.INSTANCE.getIcon(SentryBaseEvent.JsonKeys.USER), new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$Entry$ExistingAppointment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit _init_$lambda$0;
                        _init_$lambda$0 = ContactUsViewModel.Entry.ExistingAppointment._init_$lambda$0((ContactUsViewModel.Entry) obj);
                        return _init_$lambda$0;
                    }
                }, null);
                Intrinsics.checkNotNullParameter(recapState, "recapState");
                Intrinsics.checkNotNullParameter(nextAppointment, "nextAppointment");
                this.recapState = recapState;
                this.nextAppointment = nextAppointment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit _init_$lambda$0(Entry it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$BookCall;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "category", "reason", "consultantUri", "Landroid/net/Uri;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)V", "getCategory", "()Ljava/lang/String;", "getReason", "getConsultantUri", "()Landroid/net/Uri;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BookCall extends Entry {
            public static final int $stable = 8;
            private final String category;
            private final Uri consultantUri;
            private final String reason;

            public /* synthetic */ BookCall(String str, String str2, HugeIcons hugeIcons, String str3, String str4, Uri uri, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13282getContactUsBookCallTitleJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13281getContactUsBookCallSubtitleJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("calendar-03") : hugeIcons, str3, str4, uri, function1);
            }

            public final String getCategory() {
                return this.category;
            }

            public final String getReason() {
                return this.reason;
            }

            public final Uri getConsultantUri() {
                return this.consultantUri;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BookCall(String title, String subtitle, IconInterface icon, String category, String str, Uri uri, Function1<? super Entry, Unit> onClick) {
                super(title, subtitle, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.category = category;
                this.reason = str;
                this.consultantUri = uri;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$BookGroupSession;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "uri", "Landroid/net/Uri;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)V", "getUri", "()Landroid/net/Uri;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BookGroupSession extends Entry {
            public static final int $stable = 8;
            private final Uri uri;

            public /* synthetic */ BookGroupSession(String str, String str2, HugeIcons hugeIcons, Uri uri, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17274getSupportModalGroupSessionLabelJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17275getSupportModalGroupSessionSubtitleJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("calendar-03") : hugeIcons, uri, function1);
            }

            public final Uri getUri() {
                return this.uri;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BookGroupSession(String title, String subtitle, IconInterface icon, Uri uri, Function1<? super Entry, Unit> onClick) {
                super(title, subtitle, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.uri = uri;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Chat;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lkotlin/jvm/functions/Function1;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Chat extends Entry {
            public static final int $stable = 8;

            public /* synthetic */ Chat(String str, String str2, HugeIcons hugeIcons, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13284getContactUsChatTitleJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13283getContactUsChatSubtitleJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("bubble-chat") : hugeIcons, function1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Chat(String title, String subtitle, IconInterface icon, Function1<? super Entry, Unit> onClick) {
                super(title, subtitle, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Email;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "emailSubject", "emailBody", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getEmailAddress", "()Ljava/lang/String;", "getEmailSubject", "getEmailBody", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Email extends Entry {
            public static final int $stable = 8;
            private final String emailAddress;
            private final String emailBody;
            private final String emailSubject;

            public /* synthetic */ Email(String str, String str2, HugeIcons hugeIcons, String str3, String str4, String str5, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13286getContactUsEmailTitleJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13285getContactUsEmailSubtitleJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("mail-01") : hugeIcons, (i & 8) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14443getMoneyfarmSupportEmailJxLJQgU(), new MfSParam[0]) : str3, str4, str5, function1);
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getEmailSubject() {
                return this.emailSubject;
            }

            public final String getEmailBody() {
                return this.emailBody;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Email(String title, String subtitle, IconInterface icon, String emailAddress, String emailSubject, String emailBody, Function1<? super Entry, Unit> onClick) {
                super(title, subtitle, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
                Intrinsics.checkNotNullParameter(emailSubject, "emailSubject");
                Intrinsics.checkNotNullParameter(emailBody, "emailBody");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.emailAddress = emailAddress;
                this.emailSubject = emailSubject;
                this.emailBody = emailBody;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$FAQs;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "faqsUrl", "Landroid/net/Uri;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)V", "getFaqsUrl", "()Landroid/net/Uri;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class FAQs extends Entry {
            public static final int $stable = 8;
            private final Uri faqsUrl;

            public /* synthetic */ FAQs(String str, HugeIcons hugeIcons, Uri uri, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13288getContactUsFaqsTitleJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? HugeIcons.INSTANCE.getIcon("link-square-02") : hugeIcons, (i & 4) != 0 ? Uri.parse(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13289getContactUsFaqsUrlJxLJQgU(), new MfSParam[0])) : uri, function1);
            }

            public final Uri getFaqsUrl() {
                return this.faqsUrl;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FAQs(String title, IconInterface icon, Uri faqsUrl, Function1<? super Entry, Unit> onClick) {
                super(title, null, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(faqsUrl, "faqsUrl");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.faqsUrl = faqsUrl;
            }
        }

        /* compiled from: ContactUsViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry$Phone;", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$Entry;", "title", "", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPhoneNumber", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Phone extends Entry {
            public static final int $stable = 8;
            private final String phoneNumber;

            public /* synthetic */ Phone(String str, String str2, HugeIcons hugeIcons, String str3, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17276getSupportModalPhoneLabelJxLJQgU(), new MfSParam[0]) : str, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13292getContactUsPhoneSubtitleJxLJQgU(), new MfSParam[0]) : str2, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("call-02") : hugeIcons, (i & 8) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14444getMoneyfarmSupportPhoneJxLJQgU(), new MfSParam[0]) : str3, function1);
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Phone(String title, String subtitle, IconInterface icon, String phoneNumber, Function1<? super Entry, Unit> onClick) {
                super(title, subtitle, icon, onClick, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.phoneNumber = phoneNumber;
            }
        }
    }

    private final List<SortedEntry> getMEntries() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.mVariant.ordinal()];
        if (i == 1) {
            return CollectionsKt.toList(SortedEntry.getEntries());
        }
        if (i == 2) {
            EnumEntries<SortedEntry> entries = SortedEntry.getEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                if (CollectionsKt.listOf((Object[]) new SortedEntry[]{SortedEntry.Phone, SortedEntry.Email, SortedEntry.Chat}).contains((SortedEntry) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (i == 3) {
            EnumEntries<SortedEntry> entries2 = SortedEntry.getEntries();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : entries2) {
                if (CollectionsKt.listOf((Object[]) new SortedEntry[]{SortedEntry.Phone, SortedEntry.Email, SortedEntry.Chat}).contains((SortedEntry) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        EnumEntries<SortedEntry> entries3 = SortedEntry.getEntries();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : entries3) {
            if (CollectionsKt.listOf((Object[]) new SortedEntry[]{SortedEntry.BookCall, SortedEntry.Phone}).contains((SortedEntry) obj3)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List sortExistingAppointments$default(ContactUsViewModel contactUsViewModel, List list, Either either, int i, Object obj) {
        if ((i & 1) != 0) {
            either = null;
        }
        return contactUsViewModel.sortExistingAppointments(list, either);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<SortedEntry> sortExistingAppointments(List<? extends SortedEntry> list, Either<? extends MfErrorEntity, ? extends List<AppointmentEntity>> either) {
        List<AppointmentEntity> emptyList;
        if (either == null || (emptyList = either.getOrNull()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        if (((AppointmentEntity) CollectionsKt.firstOrNull((List) PhoneAppointmentUtilsKt.getNextAppointments(emptyList))) == null || !list.contains(SortedEntry.BookCall)) {
            return list;
        }
        List<SortedEntry> mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.remove(SortedEntry.BookCall);
        mutableList.add(0, SortedEntry.BookCall);
        return mutableList;
    }

    public final int getEntriesCount() {
        return getMEntries().size();
    }

    public final String getTitle() {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13291getContactUsHeadingTitleJxLJQgU(), new MfSParam[0]);
        if (this.bottomSheetContent) {
            return m12700smithersCeaDx_A;
        }
        return null;
    }

    public final String getChatUnavailableTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13231getChatNotEnabledAlertTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getChatUnavailableMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13230getChatNotEnabledAlertMessageJxLJQgU(), new MfSParam[0]);
    }

    public final String getChatUnavailableCtaClose() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
    }

    public final StateFlow<UiState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Flow<Entry> getEntryClickFlow() {
        return this.entryClickFlow;
    }

    public final void setVariant(Variant variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        this.mVariant = variant;
    }

    public final void setBookACallReason(String bookACallReason) {
        this.mBookACallReason = bookACallReason;
    }

    /* renamed from: getBookACallReason, reason: from getter */
    public final String getMBookACallReason() {
        return this.mBookACallReason;
    }

    public final void setup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ContactUsViewModel$setup$1(this, context, null), 3, null);
    }

    public final Flow<Result<Unit>> openChat(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.sfMessagingManager.openChat(context);
    }

    public final void onBottomSheetShow() {
        Trackers.trackScreen$default(this.trackers, TrackableScreen.ContactUs, null, null, null, 8, null);
    }

    public final void onMenuItemClick() {
        this.trackers.trackEvent(new TrackableEvent.ContactUs(null, 1, null));
    }

    public final void setLoading(boolean loading) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ContactUsViewModel$setLoading$1(loading, this, null), 3, null);
    }

    private final List<String> avatarImageUrls(Context context) {
        List<String> listOf;
        return (context == null || (listOf = CollectionsKt.listOf((Object[]) new String[]{ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12988getAdvisorsAvatar1ImagePathJxLJQgU()), ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12989getAdvisorsAvatar2ImagePathJxLJQgU()), ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m12990getAdvisorsAvatar3ImagePathJxLJQgU())})) == null) ? CollectionsKt.listOf((Object[]) new String[]{null, null, null}) : listOf;
    }

    private final List<String> privateConsultantImageUrl(Context context, String consultantId) {
        List<String> listOf;
        return (context == null || (listOf = CollectionsKt.listOf(ImageModel.INSTANCE.m21347cdnImageWithId9g3H42I(context, MfSSmithersKey.INSTANCE.m12987getAdvisorsAdvisorImagePathJxLJQgU(), consultantId))) == null) ? CollectionsKt.listOf((Object) null) : listOf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UiState getUiState$default(ContactUsViewModel contactUsViewModel, UiState.State state, Context context, UserEntity userEntity, ConsultantPackageLevel consultantPackageLevel, Consultant consultant, Either either, int i, Object obj) {
        if ((i & 2) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            userEntity = null;
        }
        if ((i & 8) != 0) {
            consultantPackageLevel = null;
        }
        if ((i & 16) != 0) {
            consultant = null;
        }
        if ((i & 32) != 0) {
            either = null;
        }
        return contactUsViewModel.getUiState(state, context, userEntity, consultantPackageLevel, consultant, either);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0207. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x05c6 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /* JADX WARN: Type inference failed for: r24v10, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /* JADX WARN: Type inference failed for: r24v14, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /* JADX WARN: Type inference failed for: r24v18, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /* JADX WARN: Type inference failed for: r24v20, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /* JADX WARN: Type inference failed for: r24v25, types: [com.moneyfarm.sections.contacts.ContactUsViewModel$Entry] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final UiState getUiState(UiState.State state, final Context context, UserEntity user, ConsultantPackageLevel consultantPackageLevel, Consultant consultant, Either<? extends MfErrorEntity, ? extends List<AppointmentEntity>> existingAppointments) {
        List<String> avatarImageUrls;
        String title;
        boolean z;
        List<String> list;
        UiState.Alert alert;
        UiState.Alert alert2;
        Iterator it;
        int i;
        Iterator it2;
        Entry.BookCall bookCall;
        List<AppointmentEntity> orNull;
        Entry.BookCall bookCall2;
        Entry.BookCall bookCall3;
        String str;
        Uri uri;
        Uri uri2;
        Uri parse;
        Entry.BookGroupSession bookGroupSession;
        String str2;
        UserEntity.PersonalDetails personalDetails;
        String lastName;
        UserEntity.PersonalDetails personalDetails2;
        UserEntity.Contacts contacts;
        Entry.BookCall bookCall4;
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        String m12700smithersCeaDx_A3;
        String m17273getSupportEmailSubjectJxLJQgU;
        String str3;
        String m17272getSupportEmailBodyJxLJQgU;
        UserEntity.Contacts contacts2;
        Entry.BookCall bookCall5;
        Entry.BookCall bookCall6;
        Entry.Phone phone;
        String m12700smithersCeaDx_A4;
        String m12700smithersCeaDx_A5;
        boolean z2 = consultant instanceof Consultant.Assigned;
        if (z2) {
            avatarImageUrls = privateConsultantImageUrl(context, ((Consultant.Assigned) consultant).getData().getId());
        } else {
            avatarImageUrls = avatarImageUrls(context);
        }
        if (z2) {
            Consultant.Assigned assigned = (Consultant.Assigned) consultant;
            title = assigned.getData().getName() + StringUtils.SPACE + assigned.getData().getSurname();
        } else {
            title = getTitle();
        }
        String jobTitle = z2 ? ((Consultant.Assigned) consultant).getData().getJobTitle() : null;
        int i2 = 0;
        if (Intrinsics.areEqual(state, UiState.State.Error.INSTANCE)) {
            alert2 = new UiState.Alert(AlertStyle.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12998getAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]), null, 8, null);
        } else {
            if (!Intrinsics.areEqual(state, UiState.State.Idle.INSTANCE) && !Intrinsics.areEqual(state, UiState.State.Loading.INSTANCE) && !Intrinsics.areEqual(state, UiState.State.Success.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[this.mVariant.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    z = z2;
                    list = avatarImageUrls;
                    alert = new UiState.Alert(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13280getContactUsAlertAccountEditTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13279getContactUsAlertAccountEditSubtitleJxLJQgU(), new MfSParam[0]), null, 8, null);
                } else if (i3 == 3) {
                    alert2 = new UiState.Alert(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13278getContactUsAlertAccountDeleteTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13277getContactUsAlertAccountDeleteSubtitleJxLJQgU(), new MfSParam[0]), null, 8, null);
                } else {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z = z2;
                    list = avatarImageUrls;
                    alert = null;
                }
            } else if (consultant instanceof Consultant.NotAssigned) {
                alert2 = new UiState.Alert(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17590getUserConsultantPendingAlertTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17589getUserConsultantPendingAlertMessageJxLJQgU(), new MfSParam[0]), null, 8, null);
            } else if (consultant instanceof Consultant.Error) {
                z = z2;
                list = avatarImageUrls;
                alert = new UiState.Alert(AlertStyle.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17588getUserConsultantErrorAlertTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17587getUserConsultantErrorAlertMessageJxLJQgU(), new MfSParam[0]), new AlertCta.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit uiState$lambda$8;
                        uiState$lambda$8 = ContactUsViewModel.getUiState$lambda$8(context, this);
                        return uiState$lambda$8;
                    }
                }, 2, null));
            } else {
                z = z2;
                list = avatarImageUrls;
                if (!z && !(consultant instanceof Consultant.AssignedHidden) && consultant != null) {
                    throw new NoWhenBranchMatchedException();
                }
                alert = null;
            }
            List<SortedEntry> sortExistingAppointments = sortExistingAppointments(getMEntries(), existingAppointments);
            ArrayList arrayList = new ArrayList();
            it = sortExistingAppointments.iterator();
            while (it.hasNext()) {
                switch (WhenMappings.$EnumSwitchMapping$1[((SortedEntry) it.next()).ordinal()]) {
                    case 1:
                        i = i2;
                        if (existingAppointments == null || (orNull = existingAppointments.getOrNull()) == null) {
                            it2 = it;
                            bookCall = null;
                        } else {
                            AppointmentEntity appointmentEntity = (AppointmentEntity) CollectionsKt.firstOrNull((List) PhoneAppointmentUtilsKt.getNextAppointments(orNull));
                            if (appointmentEntity != null) {
                                it2 = it;
                                bookCall3 = new Entry.ExistingAppointment(PhoneAppointmentUtilsKt.edit(PhoneAppointmentUtilsKt.getAppointmentRecapCardUiState(), toStateModel(appointmentEntity.getType()), appointmentEntity.getPhoneNumber(), appointmentEntity.getSlot()), appointmentEntity);
                            } else {
                                String bookACallCategory = getBookACallCategory();
                                if (bookACallCategory != null) {
                                    String str4 = this.mBookACallReason;
                                    if (z) {
                                        str = ((Consultant.Assigned) consultant).getData().getBookingUrl();
                                    } else if (consultant instanceof Consultant.AssignedHidden) {
                                        str = ((Consultant.AssignedHidden) consultant).getData().getBookingUrl();
                                    } else {
                                        if (!Intrinsics.areEqual(consultant, Consultant.NotAssigned.INSTANCE) && !Intrinsics.areEqual(consultant, Consultant.Error.INSTANCE) && consultant != null) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        str = null;
                                    }
                                    if (str != null) {
                                        it2 = it;
                                        uri = null;
                                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultantCalendar(null, 1, null))) {
                                            str = null;
                                        }
                                        if (str != null && (parse = Uri.parse(str)) != null) {
                                            uri2 = ContactUsUtilsKt.enrichConsultantAppointmentUri(parse, user, bookACallCategory, this.mBookACallReason);
                                            bookCall2 = new Entry.BookCall(null, null, null, bookACallCategory, str4, uri2, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    Unit uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11;
                                                    uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11 = ContactUsViewModel.getUiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                                    return uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11;
                                                }
                                            }, 7, null);
                                        }
                                    } else {
                                        it2 = it;
                                        uri = null;
                                    }
                                    uri2 = uri;
                                    bookCall2 = new Entry.BookCall(null, null, null, bookACallCategory, str4, uri2, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11;
                                            uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11 = ContactUsViewModel.getUiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                            return uiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11;
                                        }
                                    }, 7, null);
                                } else {
                                    it2 = it;
                                    bookCall2 = null;
                                }
                                bookCall3 = bookCall2;
                            }
                            bookCall = bookCall3;
                        }
                        if (bookCall == null) {
                            arrayList.add(bookCall);
                        }
                        it = it2;
                        i2 = i;
                        break;
                    case 2:
                        i = i2;
                        Object behaviourConfigOrNull = FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.BookGroupSession(), Reflection.getOrCreateKotlinClass(String.class));
                        String str5 = (String) behaviourConfigOrNull;
                        if (str5 == null || str5.length() == 0) {
                            behaviourConfigOrNull = null;
                        }
                        String str6 = (String) behaviourConfigOrNull;
                        if (str6 != null) {
                            Uri.Builder buildUpon = Uri.parse(str6).buildUpon();
                            Intrinsics.checkNotNull(buildUpon);
                            isNotAttached.addParam(buildUpon, "email", (user == null || (contacts = user.getContacts()) == null) ? null : contacts.getEmail());
                            String str7 = "";
                            if (user == null || (personalDetails2 = user.getPersonalDetails()) == null || (str2 = personalDetails2.getFirstName()) == null) {
                                str2 = "";
                            }
                            if (user != null && (personalDetails = user.getPersonalDetails()) != null && (lastName = personalDetails.getLastName()) != null) {
                                str7 = lastName;
                            }
                            isNotAttached.addParam(buildUpon, "name", str2 + StringUtils.SPACE + str7);
                            Unit unit = Unit.INSTANCE;
                            Uri build = buildUpon.build();
                            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                            bookGroupSession = new Entry.BookGroupSession(null, null, null, build, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit uiState$lambda$24$lambda$18$lambda$17;
                                    uiState$lambda$24$lambda$18$lambda$17 = ContactUsViewModel.getUiState$lambda$24$lambda$18$lambda$17(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                    return uiState$lambda$24$lambda$18$lambda$17;
                                }
                            }, 7, null);
                        } else {
                            bookGroupSession = null;
                        }
                        bookCall4 = bookGroupSession;
                        it2 = it;
                        bookCall5 = bookCall4;
                        bookCall = bookCall5;
                        if (bookCall == null) {
                        }
                        it = it2;
                        i2 = i;
                        break;
                    case 3:
                        i = i2;
                        bookCall4 = FeatureProviders.INSTANCE.isEnabled(new Feature.MobileChat()) ? new Entry.Chat(null, null, null, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit uiState$lambda$24$lambda$19;
                                uiState$lambda$24$lambda$19 = ContactUsViewModel.getUiState$lambda$24$lambda$19(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                return uiState$lambda$24$lambda$19;
                            }
                        }, 7, null) : null;
                        it2 = it;
                        bookCall5 = bookCall4;
                        bookCall = bookCall5;
                        if (bookCall == null) {
                        }
                        it = it2;
                        i2 = i;
                        break;
                    case 4:
                        if (z) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17586getUserConsultantEmailTitleJxLJQgU(), new MfSParam[i2]);
                        } else {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13286getContactUsEmailTitleJxLJQgU(), new MfSParam[i2]);
                        }
                        String str8 = m12700smithersCeaDx_A;
                        if (z) {
                            m12700smithersCeaDx_A2 = ((Consultant.Assigned) consultant).getData().getContactEmail();
                        } else {
                            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13285getContactUsEmailSubtitleJxLJQgU(), new MfSParam[i2]);
                        }
                        String str9 = m12700smithersCeaDx_A2;
                        if (z) {
                            m12700smithersCeaDx_A3 = ((Consultant.Assigned) consultant).getData().getContactEmail();
                        } else {
                            m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14443getMoneyfarmSupportEmailJxLJQgU(), new MfSParam[i2]);
                        }
                        String str10 = m12700smithersCeaDx_A3;
                        MfS.Companion companion = MfS.INSTANCE;
                        int i4 = WhenMappings.$EnumSwitchMapping$0[this.mVariant.ordinal()];
                        if (i4 == 1) {
                            m17273getSupportEmailSubjectJxLJQgU = MfSSmithersKey.INSTANCE.m17273getSupportEmailSubjectJxLJQgU();
                        } else if (i4 == 2) {
                            m17273getSupportEmailSubjectJxLJQgU = MfSSmithersKey.INSTANCE.m17271getSupportEmailAccountEditSubjectJxLJQgU();
                        } else if (i4 == 3) {
                            m17273getSupportEmailSubjectJxLJQgU = MfSSmithersKey.INSTANCE.m17269getSupportEmailAccountDeleteSubjectJxLJQgU();
                        } else {
                            if (i4 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            m17273getSupportEmailSubjectJxLJQgU = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
                        }
                        MfSParam[] mfSParamArr = new MfSParam[1];
                        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
                        if (user != null) {
                            i = i2;
                            str3 = user.getExternalId();
                        } else {
                            i = i2;
                            str3 = null;
                        }
                        mfSParamArr[i] = new MfSParam(value, str3);
                        String m12700smithersCeaDx_A6 = companion.m12700smithersCeaDx_A(m17273getSupportEmailSubjectJxLJQgU, mfSParamArr);
                        MfS.Companion companion2 = MfS.INSTANCE;
                        int i5 = WhenMappings.$EnumSwitchMapping$0[this.mVariant.ordinal()];
                        if (i5 == 1) {
                            m17272getSupportEmailBodyJxLJQgU = MfSSmithersKey.INSTANCE.m17272getSupportEmailBodyJxLJQgU();
                        } else if (i5 == 2) {
                            m17272getSupportEmailBodyJxLJQgU = MfSSmithersKey.INSTANCE.m17270getSupportEmailAccountEditBodyJxLJQgU();
                        } else if (i5 == 3) {
                            m17272getSupportEmailBodyJxLJQgU = MfSSmithersKey.INSTANCE.m17268getSupportEmailAccountDeleteBodyJxLJQgU();
                        } else {
                            if (i5 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            m17272getSupportEmailBodyJxLJQgU = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
                        }
                        MfSParam[] mfSParamArr2 = new MfSParam[2];
                        mfSParamArr2[i] = new MfSParam(MfSParam.Key.AccountId.INSTANCE, user != null ? user.getExternalId() : null);
                        mfSParamArr2[1] = new MfSParam(MfSParam.Key.Email.INSTANCE, (user == null || (contacts2 = user.getContacts()) == null) ? null : contacts2.getEmail());
                        bookCall4 = new Entry.Email(str8, str9, null, str10, m12700smithersCeaDx_A6, companion2.m12700smithersCeaDx_A(m17272getSupportEmailBodyJxLJQgU, mfSParamArr2), new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit uiState$lambda$24$lambda$20;
                                uiState$lambda$24$lambda$20 = ContactUsViewModel.getUiState$lambda$24$lambda$20(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                return uiState$lambda$24$lambda$20;
                            }
                        }, 4, null);
                        it2 = it;
                        bookCall5 = bookCall4;
                        bookCall = bookCall5;
                        if (bookCall == null) {
                        }
                        it = it2;
                        i2 = i;
                        break;
                    case 5:
                        bookCall6 = new Entry.FAQs(null, null, null, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit uiState$lambda$24$lambda$21;
                                uiState$lambda$24$lambda$21 = ContactUsViewModel.getUiState$lambda$24$lambda$21(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                return uiState$lambda$24$lambda$21;
                            }
                        }, 7, null);
                        it2 = it;
                        i = i2;
                        bookCall5 = bookCall6;
                        bookCall = bookCall5;
                        if (bookCall == null) {
                        }
                        it = it2;
                        i2 = i;
                        break;
                    case 6:
                        if (this.mVariant == Variant.Wizard && getUiState$lambda$24$hasNextAppointment(existingAppointments)) {
                            phone = null;
                        } else {
                            if (z && StringExtensionsKt.isNotNullOrEmpty(((Consultant.Assigned) consultant).getData().getPhoneNumber())) {
                                m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17591getUserConsultantPhoneTitleJxLJQgU(), new MfSParam[i2]);
                            } else {
                                m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17276getSupportModalPhoneLabelJxLJQgU(), new MfSParam[i2]);
                            }
                            String str11 = m12700smithersCeaDx_A4;
                            if (z) {
                                Consultant.Assigned assigned2 = (Consultant.Assigned) consultant;
                                if (StringExtensionsKt.isNotNullOrEmpty(assigned2.getData().getPhoneNumber())) {
                                    m12700smithersCeaDx_A5 = assigned2.getData().getPhoneNumber();
                                    if (m12700smithersCeaDx_A5 == null) {
                                        m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14444getMoneyfarmSupportPhoneJxLJQgU(), new MfSParam[i2]);
                                    }
                                    phone = new Entry.Phone(str11, null, null, m12700smithersCeaDx_A5, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit uiState$lambda$24$lambda$23;
                                            uiState$lambda$24$lambda$23 = ContactUsViewModel.getUiState$lambda$24$lambda$23(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                            return uiState$lambda$24$lambda$23;
                                        }
                                    }, 6, null);
                                }
                            }
                            m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14444getMoneyfarmSupportPhoneJxLJQgU(), new MfSParam[i2]);
                            phone = new Entry.Phone(str11, null, null, m12700smithersCeaDx_A5, new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsViewModel$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit uiState$lambda$24$lambda$23;
                                    uiState$lambda$24$lambda$23 = ContactUsViewModel.getUiState$lambda$24$lambda$23(ContactUsViewModel.this, (ContactUsViewModel.Entry) obj);
                                    return uiState$lambda$24$lambda$23;
                                }
                            }, 6, null);
                        }
                        bookCall6 = phone;
                        it2 = it;
                        i = i2;
                        bookCall5 = bookCall6;
                        bookCall = bookCall5;
                        if (bookCall == null) {
                        }
                        it = it2;
                        i2 = i;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            return new UiState(list, title, jobTitle, alert, arrayList, state, this.bottomSheetContent, consultant, consultantPackageLevel != null ? ConsultantPackageLevel.Core : consultantPackageLevel);
        }
        z = z2;
        list = avatarImageUrls;
        alert = alert2;
        List<SortedEntry> sortExistingAppointments2 = sortExistingAppointments(getMEntries(), existingAppointments);
        ArrayList arrayList2 = new ArrayList();
        it = sortExistingAppointments2.iterator();
        while (it.hasNext()) {
        }
        return new UiState(list, title, jobTitle, alert, arrayList2, state, this.bottomSheetContent, consultant, consultantPackageLevel != null ? ConsultantPackageLevel.Core : consultantPackageLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$8(Context context, ContactUsViewModel contactUsViewModel) {
        if (context != null) {
            contactUsViewModel.setup(context);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$14$lambda$13$lambda$12$lambda$11(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.BOOK_CALL));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$18$lambda$17(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.BOOK_GROUP_SESSION));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$19(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.CHAT));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$20(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.EMAIL));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$21(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.FAQs));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    private static final boolean getUiState$lambda$24$hasNextAppointment(Either<? extends MfErrorEntity, ? extends List<AppointmentEntity>> either) {
        List<AppointmentEntity> orNull;
        if (either == null || (orNull = either.getOrNull()) == null) {
            return false;
        }
        return !PhoneAppointmentUtilsKt.getNextAppointments(orNull).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUiState$lambda$24$lambda$23(ContactUsViewModel contactUsViewModel, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contactUsViewModel.trackers.trackEvent(new TrackableEvent.ContactUs(TalkToUsMode.PHONE));
        contactUsViewModel._entryClickFlow.mo9388trySendJP2dKIU(it);
        return Unit.INSTANCE;
    }

    public final void forceBookACallCategory(String category) {
        this.mBookACallForcedCategory = category;
    }

    public final String getBookACallCategory() {
        String str = this.mBookACallForcedCategory;
        if (str != null) {
            return str;
        }
        Feature.BookACall.Companion companion = Feature.BookACall.INSTANCE;
        FeatureProviders.Companion companion2 = FeatureProviders.INSTANCE;
        Feature.BookACall.Context mapTo = this.holder.mapTo();
        UserEntity cachedUserEntity = this.userDataSource.getCachedUserEntity();
        boolean z = false;
        if (cachedUserEntity != null && isNotAttached.isActiveCustomer(cachedUserEntity)) {
            z = true;
        }
        Feature.BookACall.Result result = companion.getResult((String) companion2.getBehaviourValueOrNull(new Feature.BookACall(mapTo, z, this.mBookACallReason), Reflection.getOrCreateKotlinClass(String.class)));
        Feature.BookACall.Result.On on = result instanceof Feature.BookACall.Result.On ? (Feature.BookACall.Result.On) result : null;
        if (on != null) {
            return on.getCategory();
        }
        return null;
    }

    private final CallType toStateModel(AppointmentCommons.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i == 1 || i == 2) {
            return CallType.Phone;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CallType.Video;
    }
}
