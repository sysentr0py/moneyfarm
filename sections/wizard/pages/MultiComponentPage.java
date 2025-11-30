package com.moneyfarm.sections.wizard.pages;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardDependency;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.WizardMultiComponentPageCtaBinding;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.components.AbsComponent;
import com.moneyfarm.sections.wizard.components.ActionChoiceComponent;
import com.moneyfarm.sections.wizard.components.ActionInvoker;
import com.moneyfarm.sections.wizard.components.AddressComponent;
import com.moneyfarm.sections.wizard.components.AlertComponent;
import com.moneyfarm.sections.wizard.components.BirthPlaceComponent;
import com.moneyfarm.sections.wizard.components.BooleanComponent;
import com.moneyfarm.sections.wizard.components.CitizenshipsComponent;
import com.moneyfarm.sections.wizard.components.ContactLinksComponent;
import com.moneyfarm.sections.wizard.components.ContractSignatureComponent;
import com.moneyfarm.sections.wizard.components.DateComponent;
import com.moneyfarm.sections.wizard.components.DateTimeDisplayComponent;
import com.moneyfarm.sections.wizard.components.DirectDebitTransferConfirmComponent;
import com.moneyfarm.sections.wizard.components.DisplayValueComponent;
import com.moneyfarm.sections.wizard.components.DocumentReaderComponent;
import com.moneyfarm.sections.wizard.components.DownloadLinkComponent;
import com.moneyfarm.sections.wizard.components.FeesComponent;
import com.moneyfarm.sections.wizard.components.GroupHeaderComponent;
import com.moneyfarm.sections.wizard.components.IbanComponent;
import com.moneyfarm.sections.wizard.components.InformationBoxComponent;
import com.moneyfarm.sections.wizard.components.LevelComponent;
import com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent;
import com.moneyfarm.sections.wizard.components.MultiSelectComponent;
import com.moneyfarm.sections.wizard.components.NameComponent;
import com.moneyfarm.sections.wizard.components.NotificationComponent;
import com.moneyfarm.sections.wizard.components.NumericComponent;
import com.moneyfarm.sections.wizard.components.OTPComponent;
import com.moneyfarm.sections.wizard.components.OnfidoKycComponent;
import com.moneyfarm.sections.wizard.components.ParagraphComponent;
import com.moneyfarm.sections.wizard.components.PendingActivationPollerComponent;
import com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent;
import com.moneyfarm.sections.wizard.components.PhoneNumberComponent;
import com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent;
import com.moneyfarm.sections.wizard.components.PipCreationFeedbackComponent;
import com.moneyfarm.sections.wizard.components.PortfolioAmountComponent;
import com.moneyfarm.sections.wizard.components.PortfolioOverviewComponent;
import com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent;
import com.moneyfarm.sections.wizard.components.ProductIntroductoryComponent;
import com.moneyfarm.sections.wizard.components.QuestionnaireResultsComponent;
import com.moneyfarm.sections.wizard.components.SingleSelectComponent;
import com.moneyfarm.sections.wizard.components.StepChoiceComponent;
import com.moneyfarm.sections.wizard.components.SummaryMediaComponent;
import com.moneyfarm.sections.wizard.components.SummaryTimelineComponent;
import com.moneyfarm.sections.wizard.components.TaxCountryComponent;
import com.moneyfarm.sections.wizard.components.TestComponent;
import com.moneyfarm.sections.wizard.components.TextComponent;
import com.moneyfarm.sections.wizard.components.ThemesSelectComponent;
import com.moneyfarm.sections.wizard.components.UploadComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.VMGroup;
import com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNotification;
import com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry;
import com.moneyfarm.ui.ButtonSimple;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Message;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.Koin;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.mp.KoinPlatformTools;

/* compiled from: MultiComponentPage.kt */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u0091\u00012\u00020\u00012\u00020\u0002:\n\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JP\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010A\u001a\u00020BH\u0016J\n\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020FH\u0016J\n\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u000e\u0010S\u001a\b\u0012\u0004\u0012\u00020R0QH\u0016J\u000e\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0QH\u0016J\u0012\u0010V\u001a\u00020\u00062\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J&\u0010Y\u001a\u0004\u0018\u00010D2\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010]2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J*\u0010^\u001a\u00020\u00062\u0006\u0010_\u001a\u00020D2\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010\u00102\b\u0010b\u001a\u0004\u0018\u00010cH\u0002J\u001e\u0010d\u001a\b\u0012\u0004\u0012\u00020a0\u00102\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010\u0010H\u0014J\u0018\u0010e\u001a\b\u0012\u0004\u0012\u00020f002\b\u0010b\u001a\u0004\u0018\u00010cH\u0014J\u0010\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020]H\u0002J\u0010\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u00020]H\u0014J\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020k0\u00102\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\u0010H\u0014J\u001a\u0010m\u001a\u00020\u00062\u0006\u0010_\u001a\u00020D2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u0010\u0010n\u001a\u00020\u00062\u0006\u0010o\u001a\u00020pH\u0002J\u0010\u0010n\u001a\u00020\u00062\u0006\u0010o\u001a\u00020qH\u0002J\u0010\u0010r\u001a\u00020\u00062\u0006\u0010_\u001a\u00020DH\u0016J\u0010\u0010s\u001a\u00020\u00062\u0006\u0010t\u001a\u00020XH\u0016J\u0012\u0010u\u001a\u00020\u00062\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u0010\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020xH\u0016J\b\u0010y\u001a\u00020xH\u0016J\b\u0010z\u001a\u00020\u0006H\u0016J6\u0010{\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010|\u001a\u00020x2\b\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010}\u001a\u00020\u0006H\u0016J{\u0010~\u001a\u00020\u00062\b\u0010\u007f\u001a\u0004\u0018\u00010\b2g\u0010\u0080\u0001\u001ab\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00060\u001dH\u0016J\u0012\u0010\u0081\u0001\u001a\u00020\u00062\u0007\u0010\u0082\u0001\u001a\u00020xH\u0016J.\u0010\u0083\u0001\u001a\u00020\u00062#\u0010\u0084\u0001\u001a\u001e\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u00060\u0087\u00010\u0085\u0001H\u0004J\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\bH\u0016J\u001c\u0010\u008a\u0001\u001a\u00020\u00062\u0007\u0010\u0089\u0001\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0016J\t\u0010\u008b\u0001\u001a\u00020xH\u0016J9\u0010\u008c\u0001\u001a\u00020\u00062\u0017\u0010\u008d\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u008e\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0087\u00012\u0015\u0010\u008f\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0090\u0001\u0012\u0004\u0012\u00020\u00060\u0087\u0001H\u0016R\u001a\u0010\u0016\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0086\u0001\u0010\u001b\u001an\u0012\u0004\u0012\u00020\b\u0012d\u0012b\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00060\u001d0\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u000107X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R,\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=0\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010&\"\u0004\b@\u0010(R\u001b\u0010I\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bK\u0010LR\u0010\u0010O\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020R0QX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0QX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0096\u0001"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage;", "Lcom/moneyfarm/sections/wizard/pages/AbsPage;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "()V", "onLoad", "", AddPensionActivity.STEP_ID, "", "url", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", Message.JsonKeys.PARAMS, "", "", "trackEvents", "", "Lcom/moneyfarm/data/legacy/WizardEvent;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "getLayoutRes", "", "mLoadingCounter", "getMLoadingCounter", "()I", "setMLoadingCounter", "(I)V", "mIdentifierObservers", "", "Lkotlin/Function4;", "Landroid/widget/EditText;", "Lkotlin/ParameterName;", "name", "callerEditText", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "value", "getMIdentifierObservers", "()Ljava/util/Map;", "setMIdentifierObservers", "(Ljava/util/Map;)V", "mAdapter", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "setMAdapter", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;)V", "mViewHolders", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getMViewHolders", "()Ljava/util/List;", "setMViewHolders", "(Ljava/util/List;)V", "mOnNextCallback", "Lkotlin/Function0;", "getMOnNextCallback", "()Lkotlin/jvm/functions/Function0;", "setMOnNextCallback", "(Lkotlin/jvm/functions/Function0;)V", "mDependencyObservers", "", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "getMDependencyObservers", "setMDependencyObservers", "getPageFragment", "Landroidx/fragment/app/Fragment;", "getPageFragmentVew", "Landroid/view/View;", "getPageFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getPageActivity", "Landroidx/fragment/app/FragmentActivity;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "Lkotlin/Lazy;", "mView", "mResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getActivityResultLauncher", "mPermissionLauncher", "getRequestPermissionLauncher", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "setupPage", "view", "notifications", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "group", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "getNotifications", "getComponents", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupActions", "parent", "onCreateActionsViewHolder", "onActionsMapping", "Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "actions", "onViewCreated", "loadCountries", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry;", "onShow", "onSaveInstanceState", "outState", "onViewStateRestored", "enableScroll", "enable", "", "singleComponentMode", "onNext", "setIdentifierSync", "temp", "checkContinue", "setIdentifierObserver", "componentId", "observer", "setLoading", "loading", "invokeAction", UrlHandler.ACTION, "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "getParam", "key", "setParam", "canGoBack", "updateMe", "onError", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "onSuccess", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "Companion", "DependencyObserver", "ViewHolderAction", "MultiComponentAdapter", "ComponentDefinition", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class MultiComponentPage extends AbsPage implements MultiComponentPageDelegate {
    public static final int ACTION_VIEW_TYPE = 9998;
    private static final int NOTIFICATION_VIEW_TYPE = 9999;
    private static int mScrollX;
    private static int mScrollY;

    /* renamed from: datamanager$delegate, reason: from kotlin metadata */
    private final Lazy datamanager;
    private int mLoadingCounter;
    private Function0<Unit> mOnNextCallback;
    private ActivityResultLauncher<String> mPermissionLauncher;
    private ActivityResultLauncher<Intent> mResultLauncher;
    private View mView;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private Map<String, Function4<EditText, String, String, String, Unit>> mIdentifierObservers = new LinkedHashMap();
    private MultiComponentAdapter mAdapter = new MultiComponentAdapter(new MultiComponentPage$mAdapter$1(this));
    private List<RecyclerView.ViewHolder> mViewHolders = new ArrayList();
    private Map<String, Set<DependencyObserver>> mDependencyObservers = new LinkedHashMap();

    /* compiled from: MultiComponentPage.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "", "mForcedPosition", "", "getMForcedPosition", "()I", "setMForcedPosition", "(I)V", "forcePosition", "", "position", "adapterPosition", "itemView", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface DependencyObserver {
        int adapterPosition();

        void forcePosition(int position);

        int getMForcedPosition();

        View itemView();

        void setMForcedPosition(int i);
    }

    protected List<WizardManager.WizardActionsWrapper> onActionsMapping(List<WizardManager.WizardActionsWrapper> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        return actions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiComponentPage() {
        final MultiComponentPage multiComponentPage = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Datamanager invoke() {
                ComponentCallbacks componentCallbacks = multiComponentPage;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier, objArr);
            }
        });
    }

    /* compiled from: MultiComponentPage.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J(\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u00180\u00162\u0006\u0010\u000b\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$Companion;", "", "<init>", "()V", "mScrollX", "", "mScrollY", "NOTIFICATION_VIEW_TYPE", "ACTION_VIEW_TYPE", "checkDependencies", "", "parent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "dependencies", "", "Lcom/moneyfarm/data/legacy/WizardDependency;", "observer", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "onHidden", "Lkotlin/Function0;", "", "getOnNextGroupAction", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean checkDependencies$default(Companion companion, MultiComponentPageDelegate multiComponentPageDelegate, List list, DependencyObserver dependencyObserver, Function0 function0, int i, Object obj) {
            if ((i & 8) != 0) {
                function0 = null;
            }
            return companion.checkDependencies(multiComponentPageDelegate, list, dependencyObserver, function0);
        }

        public final boolean checkDependencies(MultiComponentPageDelegate parent, List<WizardDependency> dependencies, DependencyObserver observer, final Function0<Unit> onHidden) {
            Object obj;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(observer, "observer");
            if (dependencies == null) {
                return false;
            }
            for (WizardDependency wizardDependency : dependencies) {
                String field = wizardDependency.getField();
                if (field != null) {
                    LinkedHashSet linkedHashSet = parent.getMDependencyObservers().get(field);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                    }
                    linkedHashSet.add(observer);
                    parent.getMDependencyObservers().put(field, linkedHashSet);
                    obj = parent.getManager().getValue(field);
                } else {
                    obj = null;
                }
                if (!wizardDependency.validate(obj)) {
                    observer.itemView().setVisibility(8);
                    if (onHidden == null) {
                        return true;
                    }
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$Companion$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0.this.invoke();
                        }
                    });
                    return true;
                }
            }
            observer.itemView().setVisibility(0);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<WizardAction, Function1<WizardAction, Unit>> getOnNextGroupAction(final MultiComponentPage parent) {
            return TuplesKt.to(WizardAction.INSTANCE.basePrimary(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0])), new Function1() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onNextGroupAction$lambda$4;
                    onNextGroupAction$lambda$4 = MultiComponentPage.Companion.getOnNextGroupAction$lambda$4(MultiComponentPage.this, (WizardAction) obj);
                    return onNextGroupAction$lambda$4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getOnNextGroupAction$lambda$4(MultiComponentPage multiComponentPage, WizardAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            multiComponentPage.getManager().onNextGroup();
            return Unit.INSTANCE;
        }
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void onLoad(String stepId, String url, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> params, List<WizardEvent> trackEvents) {
        super.onLoadNext(stepId, url, paramsStrategy, params, trackEvents);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    public int getLayoutRes() {
        return R.layout.wizard_multi_component_page;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public int getMLoadingCounter() {
        return this.mLoadingCounter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMLoadingCounter(int i) {
        this.mLoadingCounter = i;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Map<String, Function4<EditText, String, String, String, Unit>> getMIdentifierObservers() {
        return this.mIdentifierObservers;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMIdentifierObservers(Map<String, Function4<EditText, String, String, String, Unit>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mIdentifierObservers = map;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public MultiComponentAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMAdapter(MultiComponentAdapter multiComponentAdapter) {
        Intrinsics.checkNotNullParameter(multiComponentAdapter, "<set-?>");
        this.mAdapter = multiComponentAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public List<RecyclerView.ViewHolder> getMViewHolders() {
        return this.mViewHolders;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMViewHolders(List<RecyclerView.ViewHolder> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mViewHolders = list;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Function0<Unit> getMOnNextCallback() {
        return this.mOnNextCallback;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMOnNextCallback(Function0<Unit> function0) {
        this.mOnNextCallback = function0;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Map<String, Set<DependencyObserver>> getMDependencyObservers() {
        return this.mDependencyObservers;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMDependencyObservers(Map<String, Set<DependencyObserver>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mDependencyObservers = map;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Fragment getPageFragment() {
        return this;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public View getPageFragmentVew() {
        View view = this.mView;
        return view == null ? getView() : view;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public FragmentManager getPageFragmentManager() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public FragmentActivity getPageActivity() {
        return getActivity();
    }

    private final Datamanager getDatamanager() {
        return (Datamanager) this.datamanager.getValue();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public ActivityResultLauncher<Intent> getActivityResultLauncher() {
        ActivityResultLauncher<Intent> activityResultLauncher = this.mResultLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mResultLauncher");
        return null;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public ActivityResultLauncher<String> getRequestPermissionLauncher() {
        ActivityResultLauncher<String> activityResultLauncher = this.mPermissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPermissionLauncher");
        return null;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MultiComponentPage.onCreate$lambda$1(MultiComponentPage.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.mResultLauncher = registerForActivityResult;
        ActivityResultLauncher<String> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MultiComponentPage.onCreate$lambda$3(MultiComponentPage.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.mPermissionLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MultiComponentPage multiComponentPage, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        for (RecyclerView.ViewHolder viewHolder : multiComponentPage.getMViewHolders()) {
            AbsComponent absComponent = viewHolder instanceof AbsComponent ? (AbsComponent) viewHolder : null;
            if (absComponent != null) {
                absComponent.onActivityResult(result.getResultCode(), result.getData());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MultiComponentPage multiComponentPage, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        for (RecyclerView.ViewHolder viewHolder : multiComponentPage.getMViewHolders()) {
            AbsComponent absComponent = viewHolder instanceof AbsComponent ? (AbsComponent) viewHolder : null;
            if (absComponent != null) {
                absComponent.onRequestPermissionResult(isGranted.booleanValue());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(getLayoutRes(), container, false);
        this.mView = inflate;
        Intrinsics.checkNotNull(inflate);
        setupPage(inflate, getManager().getNotifications(), getManager().getMGroup());
        return inflate;
    }

    private final void setupPage(final View view, List<VMNotification> notifications, VMGroup group) {
        getMAdapter().setMParent(this);
        getManager().setDependenciesObserver(new Function1() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = MultiComponentPage.setupPage$lambda$6(MultiComponentPage.this, view, (String) obj);
                return unit;
            }
        });
        getMAdapter().notifyItemChanged(0);
        getMAdapter().getMNotifications().clear();
        getMAdapter().getMNotifications().addAll(getNotifications(notifications));
        getMAdapter().getMComponents().clear();
        getMAdapter().getMComponents().addAll(getComponents(group));
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.contentWrapper);
        int globalSize = getMAdapter().getGlobalSize();
        for (int i = 0; i < globalSize; i++) {
            MultiComponentAdapter mAdapter = getMAdapter();
            Intrinsics.checkNotNull(viewGroup);
            RecyclerView.ViewHolder onCreateViewHolder = mAdapter.onCreateViewHolder(viewGroup, getMAdapter().getItemViewType(i));
            getMViewHolders().add(onCreateViewHolder);
            getMAdapter().onBindViewHolder(onCreateViewHolder, i);
            viewGroup.addView(onCreateViewHolder.itemView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPage$lambda$6(final MultiComponentPage multiComponentPage, final View view, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set<DependencyObserver> set = multiComponentPage.getMDependencyObservers().get(key);
        if (set != null) {
            for (DependencyObserver dependencyObserver : set) {
                multiComponentPage.getMAdapter().onBindViewHolder(multiComponentPage.getMViewHolders().get(dependencyObserver.adapterPosition()), dependencyObserver.adapterPosition());
            }
        }
        view.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MultiComponentPage.setupPage$lambda$6$lambda$5(MultiComponentPage.this, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPage$lambda$6$lambda$5(MultiComponentPage multiComponentPage, View view) {
        View findViewById = view.findViewById(R.id.contentWrapper);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        multiComponentPage.setupActions((ViewGroup) findViewById);
        multiComponentPage.checkContinue();
    }

    protected List<VMNotification> getNotifications(List<VMNotification> notifications) {
        return notifications == null ? CollectionsKt.emptyList() : notifications;
    }

    protected List<VMComponent> getComponents(VMGroup group) {
        List<VMComponent> components;
        ArrayList arrayList = new ArrayList();
        if (group != null && (components = group.getComponents()) != null) {
            arrayList.addAll(components);
        }
        return arrayList;
    }

    private final void setupActions(ViewGroup parent) {
        ArrayList listOf;
        isNotAttached.removeLast(getMViewHolders(), getMAdapter().getMActions().size());
        getMAdapter().getMActions().clear();
        WizardManager manager = getManager();
        List<WizardManager.WizardActionsWrapper> mActions = getMAdapter().getMActions();
        if (!manager.hasNextGroup() && !manager.hasPrevGroup()) {
            listOf = manager.getActions();
        } else if (manager.hasNextGroup() && !manager.hasPrevGroup()) {
            listOf = CollectionsKt.mutableListOf(INSTANCE.getOnNextGroupAction(this));
            List<Pair<WizardAction, Function1<WizardAction, Unit>>> actions = manager.getActions();
            ArrayList arrayList = new ArrayList();
            for (Object obj : actions) {
                if (((WizardAction) ((Pair) obj).getFirst()).getType() == WizardAction.Type.Previous) {
                    arrayList.add(obj);
                }
            }
            listOf.addAll(arrayList);
        } else if (manager.hasNextGroup()) {
            listOf = CollectionsKt.listOf(INSTANCE.getOnNextGroupAction(this));
        } else {
            List<Pair<WizardAction, Function1<WizardAction, Unit>>> actions2 = manager.getActions();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : actions2) {
                if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new WizardAction.Type[]{WizardAction.Type.Primary, WizardAction.Type.Secondary}), ((WizardAction) ((Pair) obj2).getFirst()).getType())) {
                    arrayList2.add(obj2);
                }
            }
            listOf = arrayList2;
        }
        mActions.addAll(onActionsMapping(manager.sortActions(listOf)));
        onCreateActionsViewHolder(parent);
    }

    protected void onCreateActionsViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent.getChildCount() >= getMAdapter().getFirstActionPosition() + getMAdapter().getMActions().size()) {
            parent.removeViews(getMAdapter().getFirstActionPosition(), getMAdapter().getMActions().size());
        }
        Iterator<Integer> it = RangesKt.until(getMAdapter().getFirstActionPosition(), getMAdapter().getGlobalSize()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            RecyclerView.ViewHolder onCreateViewHolder = getMAdapter().onCreateViewHolder(parent, getMAdapter().getItemViewType(nextInt));
            getMViewHolders().add(onCreateViewHolder);
            getMAdapter().onBindViewHolder(onCreateViewHolder, nextInt);
            parent.addView(onCreateViewHolder.itemView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View findViewById = view.findViewById(R.id.contentWrapper);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        setupActions((ViewGroup) findViewById);
        checkContinue();
        for (VMComponent vMComponent : getMAdapter().getMComponents()) {
            if (vMComponent instanceof VMCitizenships) {
                loadCountries((VMCitizenships) vMComponent);
            } else if (vMComponent instanceof VMTaxCountry) {
                loadCountries((VMTaxCountry) vMComponent);
            }
        }
    }

    private final void loadCountries(final VMCitizenships component) {
        setLoading(true);
        getDatamanager().getNationalities(getPageActivity(), new MfClientManager.MFCallback<Pair<? extends Nationality, ? extends List<? extends Nationality>>>() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$loadCountries$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public /* bridge */ /* synthetic */ void onResponse(Pair<? extends Nationality, ? extends List<? extends Nationality>> pair) {
                onResponse2((Pair<Nationality, ? extends List<Nationality>>) pair);
            }

            /* renamed from: onResponse, reason: avoid collision after fix types in other method */
            public void onResponse2(Pair<Nationality, ? extends List<Nationality>> response) {
                MultiComponentPage.this.setLoading(false);
                component.setCountries(response);
                if (response == null) {
                    MfAlertUtils.INSTANCE.showError(MultiComponentPage.this.getPageActivity(), MfErrorEntity.EmptyError.INSTANCE);
                }
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                MultiComponentPage.this.setLoading(false);
            }
        });
    }

    private final void loadCountries(final VMTaxCountry component) {
        setLoading(true);
        getDatamanager().getTaxResidencies(getPageActivity(), new MfClientManager.MFCallback<Pair<? extends TaxCountry, ? extends List<? extends TaxCountry>>>() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$loadCountries$2
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public /* bridge */ /* synthetic */ void onResponse(Pair<? extends TaxCountry, ? extends List<? extends TaxCountry>> pair) {
                onResponse2((Pair<TaxCountry, ? extends List<TaxCountry>>) pair);
            }

            /* renamed from: onResponse, reason: avoid collision after fix types in other method */
            public void onResponse2(Pair<TaxCountry, ? extends List<TaxCountry>> response) {
                MultiComponentPage.this.setLoading(false);
                component.setTaxCountries(response);
                if (response == null) {
                    MfAlertUtils.INSTANCE.showError(MultiComponentPage.this.getPageActivity(), MfErrorEntity.EmptyError.INSTANCE);
                }
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                MultiComponentPage.this.getParent().setLoading(false);
            }
        });
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public void onShow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onShow(view);
        checkContinue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        View view = getView();
        ScrollView scrollView = view != null ? (ScrollView) view.findViewById(R.id.scrollContainer) : null;
        mScrollX = scrollView != null ? scrollView.getScrollX() : 0;
        mScrollY = scrollView != null ? scrollView.getScrollY() : 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    MultiComponentPage.onViewStateRestored$lambda$12(MultiComponentPage.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewStateRestored$lambda$12(MultiComponentPage multiComponentPage) {
        ScrollView scrollView;
        View view = multiComponentPage.getView();
        if (view != null && (scrollView = (ScrollView) view.findViewById(R.id.scrollContainer)) != null) {
            scrollView.scrollTo(mScrollX, mScrollY);
        }
        mScrollX = 0;
        mScrollY = 0;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void enableScroll(boolean enable) {
        ScrollView scrollView;
        View view = getView();
        if (view == null || (scrollView = (ScrollView) view.findViewById(R.id.scrollContainer)) == null) {
            return;
        }
        scrollView.requestDisallowInterceptTouchEvent(!enable);
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public boolean singleComponentMode() {
        List<VMComponent> components;
        WizardManager manager = getManager();
        VMGroup mGroup = manager.getMGroup();
        return mGroup != null && (components = mGroup.getComponents()) != null && components.size() == 1 && manager.getGroups().size() > 1;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void onNext() {
        Function0<Unit> mOnNextCallback = getMOnNextCallback();
        if (mOnNextCallback != null) {
            mOnNextCallback.invoke();
        } else if (getManager().hasNextGroup()) {
            getManager().onNextGroup();
        }
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setIdentifierSync(EditText callerEditText, boolean temp, String countryCode, String identifierType, String value) {
        Intrinsics.checkNotNullParameter(callerEditText, "callerEditText");
        if (!Intrinsics.areEqual(getManager().getIdentifier(temp, countryCode, identifierType), value)) {
            getManager().setIdentifier(temp, countryCode, identifierType, value);
            Iterator<T> it = getMIdentifierObservers().values().iterator();
            while (it.hasNext()) {
                ((Function4) it.next()).invoke(callerEditText, countryCode, identifierType, value);
            }
        }
        checkContinue();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void checkContinue() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MultiComponentPage.checkContinue$lambda$16(MultiComponentPage.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkContinue$lambda$16(MultiComponentPage multiComponentPage) {
        int firstActionPosition = multiComponentPage.getMAdapter().getFirstActionPosition();
        int size = multiComponentPage.getMAdapter().getMActions().size() + firstActionPosition;
        while (firstActionPosition < size) {
            multiComponentPage.getMAdapter().onBindViewHolder(multiComponentPage.getMViewHolders().get(firstActionPosition), firstActionPosition);
            firstActionPosition++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setIdentifierObserver(String componentId, Function4<? super EditText, ? super String, ? super String, ? super String, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (componentId == null) {
            return;
        }
        getMIdentifierObservers().put(componentId, observer);
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setLoading(boolean loading) {
        synchronized (this) {
            if (loading) {
                setMLoadingCounter(getMLoadingCounter() + 1);
            } else {
                setMLoadingCounter(Math.max(0, getMLoadingCounter() - 1));
            }
            if ((loading && getMLoadingCounter() == 1) || (!loading && getMLoadingCounter() == 0)) {
                getParent().setLoading(loading);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void invokeAction(final Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> action) {
        List<VMComponent> components;
        Intrinsics.checkNotNullParameter(action, "action");
        ArrayList arrayList = new ArrayList();
        final Ref.IntRef intRef = new Ref.IntRef();
        VMGroup mGroup = getManager().getMGroup();
        if (mGroup != null && (components = mGroup.getComponents()) != null) {
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                Function1<Function0<Unit>, Unit> onContinue = ((VMComponent) it.next()).getOnContinue();
                if (onContinue != null) {
                    arrayList.add(onContinue);
                }
            }
        }
        intRef.element = arrayList.size();
        if (arrayList.isEmpty()) {
            invokeAction$onCompleted(intRef, action);
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(new Function0() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeAction$lambda$20$lambda$19;
                    invokeAction$lambda$20$lambda$19 = MultiComponentPage.invokeAction$lambda$20$lambda$19(Ref.IntRef.this, action);
                    return invokeAction$lambda$20$lambda$19;
                }
            });
        }
    }

    private static final void invokeAction$onCompleted(Ref.IntRef intRef, Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> pair) {
        if (intRef.element == 0) {
            pair.getSecond().invoke(pair.getFirst());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeAction$lambda$20$lambda$19(Ref.IntRef intRef, Pair pair) {
        intRef.element--;
        invokeAction$onCompleted(intRef, pair);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public Object getParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getParent().getParams().get(key);
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setParam(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getParent().getParams().put(key, value);
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public boolean canGoBack() {
        getManager().onPrevGroup();
        return super.canGoBack();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void updateMe(Function1<? super MfErrorEntity, Unit> onError, Function1<? super UserEntity, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        getParent().updateMe(onError, onSuccess);
    }

    /* compiled from: MultiComponentPage.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016Ji\u0010\u0015\u001a\u00020\u00102\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u001b29\u0010\u001c\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u00190\u0017¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00100\u0019R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$ViewHolderAction;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/WizardMultiComponentPageCtaBinding;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/WizardMultiComponentPageCtaBinding;)V", "mForcedPosition", "", "getMForcedPosition", "()I", "setMForcedPosition", "(I)V", "forcePosition", "", "position", "adapterPosition", "itemView", "Landroid/view/View;", "setItem", "item", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "parent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "invokeAction", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ViewHolderAction extends RecyclerView.ViewHolder implements DependencyObserver {
        public static final int $stable = 8;
        private final WizardMultiComponentPageCtaBinding binding;
        private int mForcedPosition;

        /* compiled from: MultiComponentPage.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WizardAction.Type.values().length];
                try {
                    iArr[WizardAction.Type.Primary.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WizardAction.Type.Secondary.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WizardAction.Type.Previous.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ ViewHolderAction(ViewGroup viewGroup, WizardMultiComponentPageCtaBinding wizardMultiComponentPageCtaBinding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(viewGroup, wizardMultiComponentPageCtaBinding);
            if ((i & 2) != 0) {
                wizardMultiComponentPageCtaBinding = WizardMultiComponentPageCtaBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(wizardMultiComponentPageCtaBinding, "inflate(...)");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolderAction(ViewGroup viewGroup, WizardMultiComponentPageCtaBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
            this.itemView.setId(R.id.wizard_cta);
            this.mForcedPosition = -1;
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
        public int getMForcedPosition() {
            return this.mForcedPosition;
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
        public void setMForcedPosition(int i) {
            this.mForcedPosition = i;
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
        public void forcePosition(int position) {
            setMForcedPosition(position);
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
        public int adapterPosition() {
            return getBindingAdapterPosition() != -1 ? getBindingAdapterPosition() : getMForcedPosition();
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
        public View itemView() {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return itemView;
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void setItem(final Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> item, MultiComponentPageDelegate parent, final Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> invokeAction) {
            float f;
            List<VMComponent> components;
            List<VMComponent> components2;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(invokeAction, "invokeAction");
            boolean z = true;
            if (parent.singleComponentMode()) {
                List<RecyclerView.ViewHolder> mViewHolders = parent.getMViewHolders();
                if (!(mViewHolders instanceof Collection) || !mViewHolders.isEmpty()) {
                    for (RecyclerView.ViewHolder viewHolder : mViewHolders) {
                        if ((viewHolder instanceof AbsComponent) && ((AbsComponent) viewHolder).showActionInSingleComponentMode()) {
                            break;
                        }
                    }
                }
                if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new WizardAction.Type[]{WizardAction.Type.Primary, WizardAction.Type.Secondary}), item.getFirst().getType()) && parent.getMAdapter().getMActions().size() == 1) {
                    parent.setMOnNextCallback(new Function0() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$ViewHolderAction$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit item$lambda$1;
                            item$lambda$1 = MultiComponentPage.ViewHolderAction.setItem$lambda$1(Pair.this);
                            return item$lambda$1;
                        }
                    });
                    this.itemView.setVisibility(8);
                    return;
                }
            }
            this.itemView.setVisibility(0);
            if (parent.singleComponentMode()) {
                List<RecyclerView.ViewHolder> mViewHolders2 = parent.getMViewHolders();
                if (!(mViewHolders2 instanceof Collection) || !mViewHolders2.isEmpty()) {
                    for (RecyclerView.ViewHolder viewHolder2 : mViewHolders2) {
                        if ((viewHolder2 instanceof AbsComponent) && ((AbsComponent) viewHolder2).singleComponentModeEnabled()) {
                            break;
                        }
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int indexOf = parent.getMViewHolders().indexOf(this);
            if (indexOf > 0) {
                List<RecyclerView.ViewHolder> subList = parent.getMViewHolders().subList(0, indexOf);
                if (!(subList instanceof Collection) || !subList.isEmpty()) {
                    for (RecyclerView.ViewHolder viewHolder3 : subList) {
                        if (!(viewHolder3 instanceof ViewHolderAction) || viewHolder3.itemView.getVisibility() != 0) {
                        }
                    }
                }
                f = 1.0f;
                layoutParams2.weight = f;
                if (Companion.checkDependencies$default(MultiComponentPage.INSTANCE, parent, item.getFirst().getDependsOn(), this, null, 8, null)) {
                    this.binding.uiComponentBtn.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$ViewHolderAction$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MultiComponentPage.ViewHolderAction.setItem$lambda$5(Pair.this, invokeAction, view);
                        }
                    });
                    WizardAction.Type type = item.getFirst().getType();
                    int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i != -1) {
                        if (i != 1) {
                            if (i != 2 && i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ButtonSimple buttonSimple = this.binding.uiComponentBtn;
                            buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
                            ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.smithers(item.getFirst().getTitle(), new MfSParam[0]), false, 2, null);
                            buttonSimple.setEnabled(true);
                            Intrinsics.checkNotNull(buttonSimple);
                            return;
                        }
                        ButtonSimple buttonSimple2 = this.binding.uiComponentBtn;
                        buttonSimple2.setStyle(ButtonSimple.Style.Primary.INSTANCE);
                        ButtonSimple.setText$default(buttonSimple2, MfS.INSTANCE.smithers(item.getFirst().getTitle(), new MfSParam[0]), false, 2, null);
                        VMGroup mGroup = parent.getManager().getMGroup();
                        if (mGroup != null && (components = mGroup.getComponents()) != null && !components.isEmpty()) {
                            VMGroup mGroup2 = parent.getManager().getMGroup();
                            if (mGroup2 != null && (components2 = mGroup2.getComponents()) != null) {
                                List<VMComponent> list = components2;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        if (!((VMComponent) it.next()).hasValidatorAndIsValid()) {
                                        }
                                    }
                                }
                            }
                            z = false;
                            break;
                        }
                        buttonSimple2.setEnabled(z);
                        Intrinsics.checkNotNull(buttonSimple2);
                        return;
                    }
                    return;
                }
                return;
            }
            f = 0.0f;
            layoutParams2.weight = f;
            if (Companion.checkDependencies$default(MultiComponentPage.INSTANCE, parent, item.getFirst().getDependsOn(), this, null, 8, null)) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setItem$lambda$1(Pair pair) {
            ((Function1) pair.getSecond()).invoke(pair.getFirst());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setItem$lambda$5(Pair pair, Function1 function1, View view) {
            WizardAction.Type type = ((WizardAction) pair.getFirst()).getType();
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i != -1) {
                if (i == 1 || i == 2) {
                    function1.invoke(pair);
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ((Function1) pair.getSecond()).invoke(pair.getFirst());
                }
            }
        }
    }

    /* compiled from: MultiComponentPage.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BB\u00129\u0010\u0003\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0004J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0004J\u0006\u0010#\u001a\u00020\u001fJ\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001fH\u0016J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001fH\u0016RA\u0010\u0003\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "invokeAction", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "mParent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "getMParent", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "setMParent", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mActions", "", "Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "getMActions", "()Ljava/util/List;", "mNotifications", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "getMNotifications", "mComponents", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getMComponents", "getItemCount", "", "getComponentPosition", "position", "getActionPosition", "getFirstActionPosition", "getItemViewType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static class MultiComponentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int $stable = 8;
        private final Function1<Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> invokeAction;
        private final List<WizardManager.WizardActionsWrapper> mActions;
        private final List<VMComponent> mComponents;
        private final List<VMNotification> mNotifications;
        public MultiComponentPageDelegate mParent;

        /* compiled from: MultiComponentPage.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WizardComponent.Type.values().length];
                try {
                    iArr[WizardComponent.Type.ActionChoice.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WizardComponent.Type.Address.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WizardComponent.Type.Alert.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WizardComponent.Type.BirthPlace.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WizardComponent.Type.Boolean.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WizardComponent.Type.Citizenships.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WizardComponent.Type.ContactLinks.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WizardComponent.Type.ContractSignature.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WizardComponent.Type.Date.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WizardComponent.Type.DateTimeDisplay.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[WizardComponent.Type.DirectDebitTransferConfirm.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[WizardComponent.Type.DisplayValue.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[WizardComponent.Type.DocumentReader.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[WizardComponent.Type.DownloadLink.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[WizardComponent.Type.Fees.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[WizardComponent.Type.GroupHeader.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[WizardComponent.Type.Iban.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[WizardComponent.Type.InformationBox.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[WizardComponent.Type.Level.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[WizardComponent.Type.MultiDocumentReader.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[WizardComponent.Type.MultiSelect.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[WizardComponent.Type.Name.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[WizardComponent.Type.Numeric.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[WizardComponent.Type.OnfidoKyc.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[WizardComponent.Type.OTP.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[WizardComponent.Type.Paragraph.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[WizardComponent.Type.PendingActivationPoller.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[WizardComponent.Type.PhoneAppointment.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[WizardComponent.Type.PhoneNumber.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[WizardComponent.Type.PipBeneficiaries.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[WizardComponent.Type.PipCreationFeedback.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioAmount.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioOverview.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioRecommendationPreview.ordinal()] = 34;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr[WizardComponent.Type.ProductIntroductory.ordinal()] = 35;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr[WizardComponent.Type.QuestionnaireResults.ordinal()] = 36;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr[WizardComponent.Type.SingleSelect.ordinal()] = 37;
                } catch (NoSuchFieldError unused37) {
                }
                try {
                    iArr[WizardComponent.Type.StepChoice.ordinal()] = 38;
                } catch (NoSuchFieldError unused38) {
                }
                try {
                    iArr[WizardComponent.Type.SummaryMedia.ordinal()] = 39;
                } catch (NoSuchFieldError unused39) {
                }
                try {
                    iArr[WizardComponent.Type.SummaryTimeline.ordinal()] = 40;
                } catch (NoSuchFieldError unused40) {
                }
                try {
                    iArr[WizardComponent.Type.TaxCountry.ordinal()] = 41;
                } catch (NoSuchFieldError unused41) {
                }
                try {
                    iArr[WizardComponent.Type.Text.ordinal()] = 42;
                } catch (NoSuchFieldError unused42) {
                }
                try {
                    iArr[WizardComponent.Type.ThemesSelect.ordinal()] = 43;
                } catch (NoSuchFieldError unused43) {
                }
                try {
                    iArr[WizardComponent.Type.Upload.ordinal()] = 44;
                } catch (NoSuchFieldError unused44) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MultiComponentAdapter(Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> invokeAction) {
            Intrinsics.checkNotNullParameter(invokeAction, "invokeAction");
            this.invokeAction = invokeAction;
            this.mActions = new ArrayList();
            this.mNotifications = new ArrayList();
            this.mComponents = new ArrayList();
        }

        public final MultiComponentPageDelegate getMParent() {
            MultiComponentPageDelegate multiComponentPageDelegate = this.mParent;
            if (multiComponentPageDelegate != null) {
                return multiComponentPageDelegate;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mParent");
            return null;
        }

        public final void setMParent(MultiComponentPageDelegate multiComponentPageDelegate) {
            Intrinsics.checkNotNullParameter(multiComponentPageDelegate, "<set-?>");
            this.mParent = multiComponentPageDelegate;
        }

        public final List<WizardManager.WizardActionsWrapper> getMActions() {
            return this.mActions;
        }

        public final List<VMNotification> getMNotifications() {
            return this.mNotifications;
        }

        public final List<VMComponent> getMComponents() {
            return this.mComponents;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.mNotifications.size() + this.mComponents.size() + this.mActions.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final int getComponentPosition(int position) {
            return position - this.mNotifications.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final int getActionPosition(int position) {
            return (position - this.mNotifications.size()) - this.mComponents.size();
        }

        public final int getFirstActionPosition() {
            return this.mNotifications.size() + this.mComponents.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            WizardComponent.Type type;
            if (CollectionsKt.getIndices(this.mNotifications).contains(position)) {
                return MultiComponentPage.NOTIFICATION_VIEW_TYPE;
            }
            if (CollectionsKt.getIndices(this.mActions).contains(getActionPosition(position))) {
                return MultiComponentPage.ACTION_VIEW_TYPE;
            }
            VMComponent vMComponent = (VMComponent) CollectionsKt.getOrNull(this.mComponents, getComponentPosition(position));
            return (vMComponent == null || (type = vMComponent.getType()) == null) ? WizardComponent.Type.values().length : type.ordinal();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            ComponentDefinition componentDefinition;
            Intrinsics.checkNotNullParameter(parent, "parent");
            WizardComponent.Type type = (WizardComponent.Type) ArraysKt.getOrNull(WizardComponent.Type.values(), viewType);
            switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ActionChoiceComponent.class));
                    break;
                case 2:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(AddressComponent.class));
                    break;
                case 3:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(AlertComponent.class));
                    break;
                case 4:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(BirthPlaceComponent.class));
                    break;
                case 5:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(BooleanComponent.class));
                    break;
                case 6:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(CitizenshipsComponent.class));
                    break;
                case 7:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ContactLinksComponent.class));
                    break;
                case 8:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ContractSignatureComponent.class));
                    break;
                case 9:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DateComponent.class));
                    break;
                case 10:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DateTimeDisplayComponent.class));
                    break;
                case 11:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DirectDebitTransferConfirmComponent.class));
                    break;
                case 12:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DisplayValueComponent.class));
                    break;
                case 13:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DocumentReaderComponent.class));
                    break;
                case 14:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(DownloadLinkComponent.class));
                    break;
                case 15:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(FeesComponent.class));
                    break;
                case 16:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(GroupHeaderComponent.class));
                    break;
                case 17:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(IbanComponent.class));
                    break;
                case 18:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(InformationBoxComponent.class));
                    break;
                case 19:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(LevelComponent.class));
                    break;
                case 20:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(MultiDocumentReaderComponent.class));
                    break;
                case 21:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(MultiSelectComponent.class));
                    break;
                case 22:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(NameComponent.class));
                    break;
                case 23:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(NumericComponent.class));
                    break;
                case 24:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(OnfidoKycComponent.class));
                    break;
                case 25:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(OTPComponent.class));
                    break;
                case 26:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ParagraphComponent.class));
                    break;
                case 27:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PendingActivationPollerComponent.class));
                    break;
                case 28:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PhoneAppointmentComponent.class));
                    break;
                case 29:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PhoneNumberComponent.class));
                    break;
                case 30:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PipBeneficiariesComponent.class));
                    break;
                case 31:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PipCreationFeedbackComponent.class));
                    break;
                case 32:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PortfolioAmountComponent.class));
                    break;
                case 33:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PortfolioOverviewComponent.class));
                    break;
                case 34:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(PortfolioPreviewComponent.class));
                    break;
                case 35:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ProductIntroductoryComponent.class));
                    break;
                case 36:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(QuestionnaireResultsComponent.class));
                    break;
                case 37:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(SingleSelectComponent.class));
                    break;
                case 38:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(StepChoiceComponent.class));
                    break;
                case 39:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(SummaryMediaComponent.class));
                    break;
                case 40:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(SummaryTimelineComponent.class));
                    break;
                case 41:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(TaxCountryComponent.class));
                    break;
                case 42:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(TextComponent.class));
                    break;
                case 43:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ThemesSelectComponent.class));
                    break;
                case 44:
                    componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(UploadComponent.class));
                    break;
                default:
                    if (viewType == 9998) {
                        componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(ViewHolderAction.class));
                        break;
                    } else if (viewType == MultiComponentPage.NOTIFICATION_VIEW_TYPE) {
                        componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(NotificationComponent.class));
                        break;
                    } else {
                        componentDefinition = new ComponentDefinition(Reflection.getOrCreateKotlinClass(TestComponent.class));
                        break;
                    }
            }
            RecyclerView.ViewHolder viewHolder = componentDefinition.get(getMParent(), parent);
            if (viewHolder instanceof TestComponent) {
                ((TestComponent) viewHolder).collapsed(true);
            }
            return viewHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, final int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof DependencyObserver) {
                ((DependencyObserver) holder).forcePosition(position);
            }
            if (holder instanceof NotificationComponent) {
                ((NotificationComponent) holder).setupComponent(this.mNotifications.get(position), new Function0() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$MultiComponentAdapter$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onBindViewHolder$lambda$1;
                        onBindViewHolder$lambda$1 = MultiComponentPage.MultiComponentAdapter.onBindViewHolder$lambda$1(MultiComponentPage.MultiComponentAdapter.this, position);
                        return onBindViewHolder$lambda$1;
                    }
                });
                return;
            }
            if (holder instanceof ViewHolderAction) {
                ((ViewHolderAction) holder).setItem((Pair) CollectionsKt.first((List) this.mActions.get(getActionPosition(position)).getActions()), getMParent(), this.invokeAction);
                return;
            }
            if (holder instanceof AbsComponent) {
                AbsComponent absComponent = (AbsComponent) holder;
                absComponent.setupComponent(this.mComponents.get(getComponentPosition(position)));
                ActionInvoker actionInvoker = absComponent instanceof ActionInvoker ? (ActionInvoker) absComponent : null;
                if (actionInvoker != null) {
                    actionInvoker.setMInvokeAction(this.invokeAction);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onBindViewHolder$lambda$1(MultiComponentAdapter multiComponentAdapter, int i) {
            multiComponentAdapter.mNotifications.remove(i);
            multiComponentAdapter.notifyItemRemoved(i);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiComponentPage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$ComponentDefinition;", "CT", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "kClass", "Lkotlin/reflect/KClass;", "<init>", "(Lkotlin/reflect/KClass;)V", "get", "multiComponentPageDelegate", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "viewGroup", "Landroid/view/ViewGroup;", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ComponentDefinition<CT extends RecyclerView.ViewHolder> {
        private final KClass<CT> kClass;

        public ComponentDefinition(KClass<CT> kClass) {
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            this.kClass = kClass;
        }

        public final CT get(final MultiComponentPageDelegate multiComponentPageDelegate, final ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(multiComponentPageDelegate, "multiComponentPageDelegate");
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            return (CT) Koin.get$default(KoinPlatformTools.INSTANCE.defaultContext().get(), this.kClass, null, new Function0() { // from class: com.moneyfarm.sections.wizard.pages.MultiComponentPage$ComponentDefinition$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder parametersHolder;
                    parametersHolder = MultiComponentPage.ComponentDefinition.get$lambda$0(MultiComponentPageDelegate.this, viewGroup);
                    return parametersHolder;
                }
            }, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder get$lambda$0(MultiComponentPageDelegate multiComponentPageDelegate, ViewGroup viewGroup) {
            return ParametersHolderKt.parametersOf(multiComponentPageDelegate, viewGroup);
        }
    }
}
