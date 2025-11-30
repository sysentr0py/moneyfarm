package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentCellPhoneAppointmentBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.common.TimeSlotPickerActivity;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import com.moneyfarm.utils.MfTimeUtil;
import io.sentry.Session;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: CellPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0006\u0010\rJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u0003J\u0006\u0010=\u001a\u00020\u001fJ\u0006\u0010>\u001a\u00020\u001fJ\b\u0010?\u001a\u00020\u001fH\u0002J\b\u0010@\u001a\u00020\u001fH\u0002J\b\u0010A\u001a\u00020\u001fH\u0002J\b\u0010B\u001a\u00020\u001fH\u0002J\u001c\u0010C\u001a\u00020\u001f2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0002J\u0012\u0010H\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010I\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020$H\u0002J\b\u0010K\u001a\u00020\u001fH\u0002J\u000e\u0010L\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010N\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010O\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010P\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010Q\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010R\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010S\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&J\u000e\u0010T\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020&R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0011\u0010+\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b0\u0010.R(\u00101\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001f\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00108\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\u001f\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00105\"\u0004\b:\u00107¨\u0006U"}, d2 = {"Lcom/moneyfarm/ui/CellPhoneAppointment;", "Landroid/widget/FrameLayout;", "Lorg/koin/core/component/KoinComponent;", "Landroidx/lifecycle/LifecycleOwner;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "appointmentRepository", "Lcom/moneyfarm/domain/repository/AppointmentRepository;", "getAppointmentRepository", "()Lcom/moneyfarm/domain/repository/AppointmentRepository;", "appointmentRepository$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/UiComponentCellPhoneAppointmentBinding;", "vm", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment;", "setViewModel", "", "viewModel", "mLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$WeekEntry;", "slot", "", "getSlot", "()Ljava/lang/String;", "category", "getCategory", "daysHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "getDaysHeader", "()Lcom/moneyfarm/ui/HeaderSimple;", "timeHeader", "getTimeHeader", "setLoading", "Lkotlin/Function1;", "", "getSetLoading", "()Lkotlin/jvm/functions/Function1;", "setSetLoading", "(Lkotlin/jvm/functions/Function1;)V", "onSlotSelected", "getOnSlotSelected", "setOnSlotSelected", "setObserver", "lifecycleOwner", "stubSetup", "fetchTimeSlots", "onWeekChanged", "onNextWeek", "onPrevWeek", "setupPrevWeek", "setDay", "view", "Lcom/moneyfarm/ui/SelectionDetailedView;", "day", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "setTimeSlot", "setup", "weekEntry", "setCopies", "setDaysTitle", "text", "setTimeSlotsTitle", "setDaysCtaPrev", "setDaysCtaNext", "setDaysItemSlotsSuffix", "setTimeSlotsEmpty", "setTimeSlotsPickerTitle", "setTimeSlotsPickerConfirm", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellPhoneAppointment extends FrameLayout implements KoinComponent, LifecycleOwner {
    public static final int $stable = 8;

    /* renamed from: appointmentRepository$delegate, reason: from kotlin metadata */
    private final Lazy appointmentRepository;
    private final UiComponentCellPhoneAppointmentBinding binding;
    private LifecycleRegistry lifecycleRegistry;
    private final Observer<LiveDataResult<VMCellPhoneAppointment.WeekEntry>> mLiveDataObserver;
    private Function1<? super String, Unit> onSlotSelected;
    private Function1<? super Boolean, Unit> setLoading;
    private VMCellPhoneAppointment vm;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CellPhoneAppointment(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.lifecycleRegistry = lifecycleRegistry;
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        final CellPhoneAppointment cellPhoneAppointment = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appointmentRepository = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<AppointmentRepository>() { // from class: com.moneyfarm.ui.CellPhoneAppointment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.domain.repository.AppointmentRepository, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppointmentRepository invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), qualifier2, function0);
            }
        });
        UiComponentCellPhoneAppointmentBinding inflate = UiComponentCellPhoneAppointmentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.vm = new VMCellPhoneAppointment(getAppointmentRepository(), LifecycleKt.getCoroutineScope(this.lifecycleRegistry));
        this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CellPhoneAppointment.mLiveDataObserver$lambda$0(CellPhoneAppointment.this, (LiveDataResult) obj);
            }
        };
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentDaysHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentTimeHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        inflate.phoneAppointmentTimeSlots.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment._init_$lambda$2(CellPhoneAppointment.this, view);
            }
        });
        LinkSimple linkSimple = inflate.phoneAppointmentPrev;
        LinkSimple.setIcon$default(linkSimple, HugeIcons.INSTANCE.getIcon("arrow-left-01"), null, Unicons.Common.AngleLeft.getSize(), 0, 10, null);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onPrevWeek();
            }
        });
        LinkSimple linkSimple2 = inflate.phoneAppointmentNext;
        LinkSimple.setIcon$default(linkSimple2, null, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, 9, null);
        linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onNextWeek();
            }
        });
        setCopies();
        setupPrevWeek();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CellPhoneAppointment(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.lifecycleRegistry = lifecycleRegistry;
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        final CellPhoneAppointment cellPhoneAppointment = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appointmentRepository = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<AppointmentRepository>() { // from class: com.moneyfarm.ui.CellPhoneAppointment$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.domain.repository.AppointmentRepository, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppointmentRepository invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), qualifier2, function0);
            }
        });
        UiComponentCellPhoneAppointmentBinding inflate = UiComponentCellPhoneAppointmentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.vm = new VMCellPhoneAppointment(getAppointmentRepository(), LifecycleKt.getCoroutineScope(this.lifecycleRegistry));
        this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CellPhoneAppointment.mLiveDataObserver$lambda$0(CellPhoneAppointment.this, (LiveDataResult) obj);
            }
        };
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentDaysHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentTimeHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        inflate.phoneAppointmentTimeSlots.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment._init_$lambda$2(CellPhoneAppointment.this, view);
            }
        });
        LinkSimple linkSimple = inflate.phoneAppointmentPrev;
        LinkSimple.setIcon$default(linkSimple, HugeIcons.INSTANCE.getIcon("arrow-left-01"), null, Unicons.Common.AngleLeft.getSize(), 0, 10, null);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onPrevWeek();
            }
        });
        LinkSimple linkSimple2 = inflate.phoneAppointmentNext;
        LinkSimple.setIcon$default(linkSimple2, null, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, 9, null);
        linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onNextWeek();
            }
        });
        setCopies();
        setupPrevWeek();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CellPhoneAppointment(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.lifecycleRegistry = lifecycleRegistry;
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        final CellPhoneAppointment cellPhoneAppointment = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appointmentRepository = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<AppointmentRepository>() { // from class: com.moneyfarm.ui.CellPhoneAppointment$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.domain.repository.AppointmentRepository, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppointmentRepository invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), qualifier2, function0);
            }
        });
        UiComponentCellPhoneAppointmentBinding inflate = UiComponentCellPhoneAppointmentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.vm = new VMCellPhoneAppointment(getAppointmentRepository(), LifecycleKt.getCoroutineScope(this.lifecycleRegistry));
        this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CellPhoneAppointment.mLiveDataObserver$lambda$0(CellPhoneAppointment.this, (LiveDataResult) obj);
            }
        };
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentDaysHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        HeaderSimple.setPaddingRes$default(inflate.phoneAppointmentTimeHeader, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        inflate.phoneAppointmentTimeSlots.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment._init_$lambda$2(CellPhoneAppointment.this, view);
            }
        });
        LinkSimple linkSimple = inflate.phoneAppointmentPrev;
        LinkSimple.setIcon$default(linkSimple, HugeIcons.INSTANCE.getIcon("arrow-left-01"), null, Unicons.Common.AngleLeft.getSize(), 0, 10, null);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onPrevWeek();
            }
        });
        LinkSimple linkSimple2 = inflate.phoneAppointmentNext;
        LinkSimple.setIcon$default(linkSimple2, null, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, 9, null);
        linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.this.onNextWeek();
            }
        });
        setCopies();
        setupPrevWeek();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    private final AppointmentRepository getAppointmentRepository() {
        return (AppointmentRepository) this.appointmentRepository.getValue();
    }

    public final void setViewModel(VMCellPhoneAppointment viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.vm = viewModel;
        setCopies();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLiveDataObserver$lambda$0(CellPhoneAppointment cellPhoneAppointment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Success) {
            cellPhoneAppointment.setup((VMCellPhoneAppointment.WeekEntry) ((LiveDataResult.Success) it).getData());
            Function1<? super Boolean, Unit> function1 = cellPhoneAppointment.setLoading;
            if (function1 != null) {
                function1.invoke(false);
                return;
            }
            return;
        }
        if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            Function1<? super Boolean, Unit> function12 = cellPhoneAppointment.setLoading;
            if (function12 != null) {
                function12.invoke(false);
                return;
            }
            return;
        }
        if (!(it instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        Function1<? super Boolean, Unit> function13 = cellPhoneAppointment.setLoading;
        if (function13 != null) {
            function13.invoke(Boolean.valueOf(((LiveDataResult.Loading) it).getLoading()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(final CellPhoneAppointment cellPhoneAppointment, View view) {
        List<String> emptyList;
        TimeSlotPickerActivity.Companion companion = TimeSlotPickerActivity.INSTANCE;
        Context context = view.getContext();
        String timeSlotsPickerTitle = cellPhoneAppointment.vm.getTimeSlotsPickerTitle();
        String timeSlotsPickerConfirm = cellPhoneAppointment.vm.getTimeSlotsPickerConfirm();
        VMCellPhoneAppointment.DayEntry day = cellPhoneAppointment.vm.getDay();
        if (day == null || (emptyList = day.getSlots()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        companion.launch(context, timeSlotsPickerTitle, timeSlotsPickerConfirm, emptyList, cellPhoneAppointment.vm.getSlot(), new Function1() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CellPhoneAppointment.lambda$2$lambda$1(CellPhoneAppointment.this, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$2$lambda$1(CellPhoneAppointment cellPhoneAppointment, String str) {
        cellPhoneAppointment.setTimeSlot(str);
        return Unit.INSTANCE;
    }

    public final String getSlot() {
        return this.vm.getSlot();
    }

    public final String getCategory() {
        return this.vm.getCategory();
    }

    public final HeaderSimple getDaysHeader() {
        HeaderSimple phoneAppointmentDaysHeader = this.binding.phoneAppointmentDaysHeader;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDaysHeader, "phoneAppointmentDaysHeader");
        return phoneAppointmentDaysHeader;
    }

    public final HeaderSimple getTimeHeader() {
        HeaderSimple phoneAppointmentTimeHeader = this.binding.phoneAppointmentTimeHeader;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentTimeHeader, "phoneAppointmentTimeHeader");
        return phoneAppointmentTimeHeader;
    }

    public final Function1<Boolean, Unit> getSetLoading() {
        return this.setLoading;
    }

    public final void setSetLoading(Function1<? super Boolean, Unit> function1) {
        this.setLoading = function1;
    }

    public final Function1<String, Unit> getOnSlotSelected() {
        return this.onSlotSelected;
    }

    public final void setOnSlotSelected(Function1<? super String, Unit> function1) {
        this.onSlotSelected = function1;
    }

    public final void setObserver(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
        this.vm.getLiveData().removeObserver(this.mLiveDataObserver);
        this.vm.getLiveData().observe(lifecycleOwner, this.mLiveDataObserver);
    }

    public final void stubSetup() {
        this.vm.stubSetup();
    }

    public final void fetchTimeSlots() {
        this.vm.fetchTimeSlots();
    }

    private final void onWeekChanged() {
        setupPrevWeek();
        this.vm.onSlotSelected(null);
        setDay(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNextWeek() {
        this.vm.onNextWeek();
        onWeekChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPrevWeek() {
        this.vm.onPrevWeek();
        onWeekChanged();
    }

    private final void setupPrevWeek() {
        this.binding.phoneAppointmentPrev.setVisibility(this.vm.showPrevWeek() ? 0 : 4);
    }

    private final void setDay(SelectionDetailedView view, VMCellPhoneAppointment.DayEntry day) {
        List<String> slots;
        this.vm.onDaySelected(day);
        if (view != null) {
            view.setSelected(true);
        }
        String slot = this.vm.getSlot();
        if (slot == null) {
            slot = (day == null || (slots = day.getSlots()) == null) ? null : (String) CollectionsKt.firstOrNull((List) slots);
        }
        setTimeSlot(slot);
    }

    private final void setTimeSlot(String slot) {
        this.vm.onSlotSelected(slot);
        Function1<? super String, Unit> function1 = this.onSlotSelected;
        if (function1 != null) {
            function1.invoke(slot);
        }
        if (slot == null) {
            SelectionDetailedView.setText$default(this.binding.phoneAppointmentTimeSlots, this.vm.getTimeSlotsEmpty(), null, null, 6, null);
            this.binding.phoneAppointmentTimeSlots.hideState();
            this.binding.phoneAppointmentTimeSlots.enabled(false);
        } else {
            SelectionDetailedView.setText$default(this.binding.phoneAppointmentTimeSlots, MfStringUtils.INSTANCE.formatTimeShort(MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(slot)), null, null, 6, null);
            SelectionBaseView.showChevron$default(this.binding.phoneAppointmentTimeSlots, false, 1, null);
            this.binding.phoneAppointmentTimeSlots.enabled(true);
        }
    }

    private static final void setup$applyStyle(SelectionDetailedView selectionDetailedView) {
        TextView header = selectionDetailedView.getHeader();
        TextViewCompat.setTextAppearance(header, com.moneyfarm.designSystem.R.style.Body1);
        DSExtensionsKt.setTextColorRes(header, com.moneyfarm.designSystem.R.color.TextLabelLight);
        View dividerHeaderText = selectionDetailedView.getDividerHeaderText();
        dividerHeaderText.getLayoutParams().height = dividerHeaderText.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        TextView text = selectionDetailedView.getText();
        TextViewCompat.setTextAppearance(text, com.moneyfarm.designSystem.R.style.Number1);
        DSExtensionsKt.setTextColorRes(text, com.moneyfarm.designSystem.R.color.TextLabelRegular);
        View dividerTextFooter = selectionDetailedView.getDividerTextFooter();
        dividerTextFooter.getLayoutParams().height = dividerTextFooter.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        TextView footer = selectionDetailedView.getFooter();
        TextViewCompat.setTextAppearance(footer, com.moneyfarm.designSystem.R.style.Footer1);
        DSExtensionsKt.setTextColorRes(footer, com.moneyfarm.designSystem.R.color.TextLabelLight);
    }

    private static final void setup$setup(final CellPhoneAppointment cellPhoneAppointment, final SelectionDetailedView selectionDetailedView, final VMCellPhoneAppointment.DayEntry dayEntry) {
        if (dayEntry == null) {
            selectionDetailedView.setVisibility(8);
            return;
        }
        setup$applyStyle(selectionDetailedView);
        SelectionDetailedView.setHeader$default(selectionDetailedView, cellPhoneAppointment.vm.month(dayEntry), 1, false, 4, null);
        SelectionDetailedView.setText$default(selectionDetailedView, cellPhoneAppointment.vm.date(dayEntry), 1, null, 4, null);
        SelectionDetailedView.setFooter$default(selectionDetailedView, cellPhoneAppointment.vm.slots(dayEntry), 1, false, 4, null);
        selectionDetailedView.enabled(!dayEntry.getSlots().isEmpty());
        selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CellPhoneAppointment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CellPhoneAppointment.setup$setup$lambda$13(CellPhoneAppointment.this, selectionDetailedView, dayEntry, view);
            }
        });
        selectionDetailedView.setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$setup$lambda$13(CellPhoneAppointment cellPhoneAppointment, SelectionDetailedView selectionDetailedView, VMCellPhoneAppointment.DayEntry dayEntry, View view) {
        cellPhoneAppointment.vm.onSlotSelected(null);
        SelectionDetailedView phoneAppointmentDayMon = cellPhoneAppointment.binding.phoneAppointmentDayMon;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayMon, "phoneAppointmentDayMon");
        SelectionDetailedView phoneAppointmentDayTue = cellPhoneAppointment.binding.phoneAppointmentDayTue;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayTue, "phoneAppointmentDayTue");
        SelectionDetailedView phoneAppointmentDayWed = cellPhoneAppointment.binding.phoneAppointmentDayWed;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayWed, "phoneAppointmentDayWed");
        SelectionDetailedView phoneAppointmentDayThu = cellPhoneAppointment.binding.phoneAppointmentDayThu;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayThu, "phoneAppointmentDayThu");
        SelectionDetailedView phoneAppointmentDayFri = cellPhoneAppointment.binding.phoneAppointmentDayFri;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayFri, "phoneAppointmentDayFri");
        setup$setup$resetViews(phoneAppointmentDayMon, phoneAppointmentDayTue, phoneAppointmentDayWed, phoneAppointmentDayThu, phoneAppointmentDayFri);
        cellPhoneAppointment.setDay(selectionDetailedView, dayEntry);
    }

    private final void setup(VMCellPhoneAppointment.WeekEntry weekEntry) {
        SelectionDetailedView selectionDetailedView;
        SelectionDetailedView phoneAppointmentDayMon = this.binding.phoneAppointmentDayMon;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayMon, "phoneAppointmentDayMon");
        setup$setup(this, phoneAppointmentDayMon, (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(weekEntry.getDays(), 0));
        SelectionDetailedView phoneAppointmentDayTue = this.binding.phoneAppointmentDayTue;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayTue, "phoneAppointmentDayTue");
        setup$setup(this, phoneAppointmentDayTue, (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(weekEntry.getDays(), 1));
        SelectionDetailedView phoneAppointmentDayWed = this.binding.phoneAppointmentDayWed;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayWed, "phoneAppointmentDayWed");
        setup$setup(this, phoneAppointmentDayWed, (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(weekEntry.getDays(), 2));
        SelectionDetailedView phoneAppointmentDayThu = this.binding.phoneAppointmentDayThu;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayThu, "phoneAppointmentDayThu");
        setup$setup(this, phoneAppointmentDayThu, (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(weekEntry.getDays(), 3));
        SelectionDetailedView phoneAppointmentDayFri = this.binding.phoneAppointmentDayFri;
        Intrinsics.checkNotNullExpressionValue(phoneAppointmentDayFri, "phoneAppointmentDayFri");
        setup$setup(this, phoneAppointmentDayFri, (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(weekEntry.getDays(), 4));
        int indexOf = CollectionsKt.indexOf((List<? extends VMCellPhoneAppointment.DayEntry>) weekEntry.getDays(), this.vm.getDay());
        if (indexOf == 0) {
            selectionDetailedView = this.binding.phoneAppointmentDayMon;
        } else if (indexOf == 1) {
            selectionDetailedView = this.binding.phoneAppointmentDayTue;
        } else if (indexOf == 2) {
            selectionDetailedView = this.binding.phoneAppointmentDayWed;
        } else if (indexOf == 3) {
            selectionDetailedView = this.binding.phoneAppointmentDayThu;
        } else {
            selectionDetailedView = indexOf != 4 ? null : this.binding.phoneAppointmentDayFri;
        }
        setDay(selectionDetailedView, this.vm.getDay());
        setupPrevWeek();
    }

    private final void setCopies() {
        setDaysTitle(this.vm.getDaysTitle());
        setTimeSlotsTitle(this.vm.getTimeSlotsTitle());
        setDaysCtaPrev(this.vm.getDaysCtaPrev());
        setDaysCtaNext(this.vm.getDaysCtaNext());
    }

    public final void setDaysTitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setDaysTitle(text);
        HeaderSimple.setSubtitle$default(this.binding.phoneAppointmentDaysHeader, text, 0, 2, null);
    }

    public final void setTimeSlotsTitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setTimeSlotsTitle(text);
        HeaderSimple.setSubtitle$default(this.binding.phoneAppointmentTimeHeader, text, 0, 2, null);
    }

    public final void setDaysCtaPrev(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setDaysCtaPrev(text);
        this.binding.phoneAppointmentPrev.setText(text);
    }

    public final void setDaysCtaNext(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setDaysCtaNext(text);
        this.binding.phoneAppointmentNext.setText(text);
    }

    public final void setDaysItemSlotsSuffix(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setDaysItemSlotsSuffix(text);
    }

    public final void setTimeSlotsEmpty(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setTimeSlotsEmpty(text);
    }

    public final void setTimeSlotsPickerTitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setTimeSlotsPickerTitle(text);
    }

    public final void setTimeSlotsPickerConfirm(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vm.setTimeSlotsPickerConfirm(text);
    }

    private static final void setup$setup$resetViews(SelectionDetailedView... selectionDetailedViewArr) {
        for (SelectionDetailedView selectionDetailedView : selectionDetailedViewArr) {
            selectionDetailedView.setSelected(false);
        }
    }
}
