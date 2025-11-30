package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioAmount;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.CellNotification;
import com.moneyfarm.ui.HeaderSection;
import defpackage.getReadableAddress;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PortfolioAmountComponent.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001cH\u0002J(\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0018\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0018\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0018\u0010&\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioAmountComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mOneTimePersonalCell", "Lcom/moneyfarm/ui/CellFormItemInputAmount;", "mMonthlyPersonalCell", "mOneTimeEmployerCell", "mMonthlyEmployerCell", "mOneTimeTransferCell", "mConstraintAlert", "Lcom/moneyfarm/ui/CellNotification;", "mProduct", "", "mThresholdType", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupCells", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioAmount;", "setupCell", "cell", "constraint", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "value", "Ljava/math/BigDecimal;", "onOneTimePersonalChange", "onMonthlyPersonalChange", "onOneTimeEmployerChange", "onMonthlyEmployerChange", "onOneTimeTransferChange", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioAmountComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    private CellNotification mConstraintAlert;
    private CellFormItemInputAmount mMonthlyEmployerCell;
    private CellFormItemInputAmount mMonthlyPersonalCell;
    private CellFormItemInputAmount mOneTimeEmployerCell;
    private CellFormItemInputAmount mOneTimePersonalCell;
    private CellFormItemInputAmount mOneTimeTransferCell;
    private String mProduct;
    private String mThresholdType;

    /* compiled from: PortfolioAmountComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioType.values().length];
            try {
                iArr[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioType.SIPPv2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PortfolioType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PortfolioType.PIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PortfolioType.LIFE_INSURANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioAmountComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, Datamanager datamanager, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, datamanager, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioAmountComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, Datamanager datamanager, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        this.itemView.setId(R.id.wizard_portfolio_amount_component);
        this.mProduct = "";
        this.mThresholdType = "";
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPortfolioAmount) {
            Object param = component.getParam("product");
            String str = param instanceof String ? (String) param : null;
            if (str == null) {
                str = "";
            }
            Object param2 = component.getParam("thresholdType");
            String str2 = param2 instanceof String ? (String) param2 : null;
            this.mThresholdType = str2 != null ? str2 : "";
            if (Intrinsics.areEqual(this.mProduct, str)) {
                return;
            }
            setupCells((VMPortfolioAmount) component);
            getParent().setLoading(true);
            LifecycleCoroutineScope componentScope = getComponentScope();
            if (componentScope != null) {
                BuildersKt__Builders_commonKt.launch$default(componentScope, null, null, new PortfolioAmountComponent$setupComponent$1(this, str, component, null), 3, null);
            }
        }
    }

    private final void setupCells(VMPortfolioAmount component) {
        PortfolioType portfolioType;
        this.binding.contentWrapper.removeAllViews();
        this.mOneTimePersonalCell = null;
        this.mMonthlyPersonalCell = null;
        this.mOneTimeEmployerCell = null;
        this.mMonthlyEmployerCell = null;
        this.mOneTimeTransferCell = null;
        this.mConstraintAlert = null;
        component.setConstraintAlert(null);
        Object param = component.getParam("portfolioType");
        String str = param instanceof String ? (String) param : null;
        PortfolioType[] values = PortfolioType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                portfolioType = null;
                break;
            }
            portfolioType = values[i];
            PortfolioType portfolioType2 = portfolioType;
            if (str != null && StringsKt.equals(str, portfolioType2.getKey(), true)) {
                break;
            } else {
                i++;
            }
        }
        PortfolioType portfolioType3 = portfolioType;
        switch (portfolioType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[portfolioType3.ordinal()]) {
            case -1:
            case 6:
            case 7:
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                setupCells$addPersonal(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17755getWizardComponentPortfolioAmountGIAFieldOneTimePersonalJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17754getWizardComponentPortfolioAmountGIAFieldMonthlyPersonalJxLJQgU(), new MfSParam[0]));
                break;
            case 2:
                setupCells$addPersonal(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17757getWizardComponentPortfolioAmountISAFieldOneTimePersonalJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17756getWizardComponentPortfolioAmountISAFieldMonthlyPersonalJxLJQgU(), new MfSParam[0]));
                break;
            case 3:
                setupCells$addPersonal(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17759x8ed9a270(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17758xa1a0ac2a(), new MfSParam[0]));
                break;
            case 4:
            case 5:
                setupCells$addHeader(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17768getWizardComponentPortfolioAmountSIPPPersonalTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17767getWizardComponentPortfolioAmountSIPPPersonalSubtitleJxLJQgU(), new MfSParam[0]));
                setupCells$addPersonal(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17765xc23441f9(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17763xd4fb4bb3(), new MfSParam[0]));
                setupCells$addHeader(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17761getWizardComponentPortfolioAmountSIPPEmployerTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17760getWizardComponentPortfolioAmountSIPPEmployerSubtitleJxLJQgU(), new MfSParam[0]));
                setupCells$addEmployer(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17764x470e5774(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17762x59d5612e(), new MfSParam[0]));
                setupCells$addHeader(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17770getWizardComponentPortfolioAmountSIPPTransferTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17769getWizardComponentPortfolioAmountSIPPTransferSubtitleJxLJQgU(), new MfSParam[0]));
                setupCells$addTransfer(this, component, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17766xf2b7f8a4(), new MfSParam[0]));
                setupCells$addAlert(this, component);
                break;
        }
        CellFormItemInputAmount cellFormItemInputAmount = this.mOneTimePersonalCell;
        if (cellFormItemInputAmount != null) {
            cellFormItemInputAmount.setEditorActionNext(this.mMonthlyPersonalCell);
        }
        CellFormItemInputAmount cellFormItemInputAmount2 = this.mMonthlyPersonalCell;
        if (cellFormItemInputAmount2 != null) {
            cellFormItemInputAmount2.setEditorActionNext(this.mOneTimeEmployerCell);
        }
        CellFormItemInputAmount cellFormItemInputAmount3 = this.mOneTimeEmployerCell;
        if (cellFormItemInputAmount3 != null) {
            cellFormItemInputAmount3.setEditorActionNext(this.mMonthlyEmployerCell);
        }
        CellFormItemInputAmount cellFormItemInputAmount4 = this.mMonthlyEmployerCell;
        if (cellFormItemInputAmount4 != null) {
            cellFormItemInputAmount4.setEditorActionNext(this.mOneTimeTransferCell);
        }
        CellFormItemInputAmount cellFormItemInputAmount5 = this.mOneTimeTransferCell;
        if (cellFormItemInputAmount5 != null) {
            cellFormItemInputAmount5.setEditorActionNext(null);
        }
    }

    private static final void setupCells$addHeader(PortfolioAmountComponent portfolioAmountComponent, String str, String str2) {
        Context context = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSection headerSection = new HeaderSection(context);
        headerSection.setTitle(str);
        headerSection.setSubtitle(str2);
        portfolioAmountComponent.binding.contentWrapper.addView(headerSection);
    }

    private static final void setupCells$addPersonal(final PortfolioAmountComponent portfolioAmountComponent, final VMPortfolioAmount vMPortfolioAmount, String str, String str2) {
        Context context = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(context, null, 0, 6, null);
        Double oneTimePersonal = vMPortfolioAmount.getOneTimePersonal();
        portfolioAmountComponent.setup(cellFormItemInputAmount, Double.valueOf(oneTimePersonal != null ? oneTimePersonal.doubleValue() : 0.0d), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addPersonal$lambda$0(PortfolioAmountComponent.this, vMPortfolioAmount, cellFormItemInputAmount, (CharSequence) obj);
                return unit;
            }
        });
        cellFormItemInputAmount.setLabelText(str);
        portfolioAmountComponent.binding.contentWrapper.addView(cellFormItemInputAmount);
        portfolioAmountComponent.mOneTimePersonalCell = cellFormItemInputAmount;
        Context context2 = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final CellFormItemInputAmount cellFormItemInputAmount2 = new CellFormItemInputAmount(context2, null, 0, 6, null);
        Double monthlyPersonal = vMPortfolioAmount.getMonthlyPersonal();
        portfolioAmountComponent.setup(cellFormItemInputAmount2, Double.valueOf(monthlyPersonal != null ? monthlyPersonal.doubleValue() : 0.0d), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addPersonal$lambda$1(PortfolioAmountComponent.this, vMPortfolioAmount, cellFormItemInputAmount2, (CharSequence) obj);
                return unit;
            }
        });
        cellFormItemInputAmount2.setLabelText(str2);
        portfolioAmountComponent.binding.contentWrapper.addView(cellFormItemInputAmount2);
        portfolioAmountComponent.mMonthlyPersonalCell = cellFormItemInputAmount2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addPersonal$lambda$0(PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount, CellFormItemInputAmount cellFormItemInputAmount, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAmountComponent.onOneTimePersonalChange(vMPortfolioAmount, cellFormItemInputAmount);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addPersonal$lambda$1(PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount, CellFormItemInputAmount cellFormItemInputAmount, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAmountComponent.onMonthlyPersonalChange(vMPortfolioAmount, cellFormItemInputAmount);
        return Unit.INSTANCE;
    }

    private static final void setupCells$addEmployer(final PortfolioAmountComponent portfolioAmountComponent, final VMPortfolioAmount vMPortfolioAmount, String str, String str2) {
        Context context = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(context, null, 0, 6, null);
        Double oneTimeEmployer = vMPortfolioAmount.getOneTimeEmployer();
        portfolioAmountComponent.setup(cellFormItemInputAmount, Double.valueOf(oneTimeEmployer != null ? oneTimeEmployer.doubleValue() : 0.0d), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addEmployer$lambda$2(PortfolioAmountComponent.this, vMPortfolioAmount, cellFormItemInputAmount, (CharSequence) obj);
                return unit;
            }
        });
        cellFormItemInputAmount.setLabelText(str);
        portfolioAmountComponent.binding.contentWrapper.addView(cellFormItemInputAmount);
        portfolioAmountComponent.mOneTimeEmployerCell = cellFormItemInputAmount;
        Context context2 = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final CellFormItemInputAmount cellFormItemInputAmount2 = new CellFormItemInputAmount(context2, null, 0, 6, null);
        Double monthlyEmployer = vMPortfolioAmount.getMonthlyEmployer();
        portfolioAmountComponent.setup(cellFormItemInputAmount2, Double.valueOf(monthlyEmployer != null ? monthlyEmployer.doubleValue() : 0.0d), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addEmployer$lambda$3(PortfolioAmountComponent.this, vMPortfolioAmount, cellFormItemInputAmount2, (CharSequence) obj);
                return unit;
            }
        });
        cellFormItemInputAmount2.setLabelText(str2);
        portfolioAmountComponent.binding.contentWrapper.addView(cellFormItemInputAmount2);
        portfolioAmountComponent.mMonthlyEmployerCell = cellFormItemInputAmount2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addEmployer$lambda$2(PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount, CellFormItemInputAmount cellFormItemInputAmount, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAmountComponent.onOneTimeEmployerChange(vMPortfolioAmount, cellFormItemInputAmount);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addEmployer$lambda$3(PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount, CellFormItemInputAmount cellFormItemInputAmount, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAmountComponent.onMonthlyEmployerChange(vMPortfolioAmount, cellFormItemInputAmount);
        return Unit.INSTANCE;
    }

    private static final void setupCells$addTransfer(final PortfolioAmountComponent portfolioAmountComponent, final VMPortfolioAmount vMPortfolioAmount, String str) {
        Context context = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(context, null, 0, 6, null);
        Double oneTimeTransfer = vMPortfolioAmount.getOneTimeTransfer();
        portfolioAmountComponent.setup(cellFormItemInputAmount, Double.valueOf(oneTimeTransfer != null ? oneTimeTransfer.doubleValue() : 0.0d), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addTransfer$lambda$4(PortfolioAmountComponent.this, vMPortfolioAmount, cellFormItemInputAmount, (CharSequence) obj);
                return unit;
            }
        });
        cellFormItemInputAmount.setLabelText(str);
        portfolioAmountComponent.binding.contentWrapper.addView(cellFormItemInputAmount);
        portfolioAmountComponent.mOneTimeTransferCell = cellFormItemInputAmount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addTransfer$lambda$4(PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount, CellFormItemInputAmount cellFormItemInputAmount, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAmountComponent.onOneTimeTransferChange(vMPortfolioAmount, cellFormItemInputAmount);
        return Unit.INSTANCE;
    }

    private static final void setupCells$addAlert(final PortfolioAmountComponent portfolioAmountComponent, VMPortfolioAmount vMPortfolioAmount) {
        Context context = portfolioAmountComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellNotification cellNotification = new CellNotification(context);
        cellNotification.setStyle(NotificationType.Info.INSTANCE);
        cellNotification.setVisibility(8);
        portfolioAmountComponent.binding.contentWrapper.addView(cellNotification);
        portfolioAmountComponent.mConstraintAlert = cellNotification;
        vMPortfolioAmount.setConstraintAlert(new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioAmountComponent$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = PortfolioAmountComponent.setupCells$addAlert$lambda$5(PortfolioAmountComponent.this, (String) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCells$addAlert$lambda$5(PortfolioAmountComponent portfolioAmountComponent, String str) {
        CellNotification cellNotification = portfolioAmountComponent.mConstraintAlert;
        if (cellNotification != null) {
            cellNotification.setText(str);
        }
        CellNotification cellNotification2 = portfolioAmountComponent.mConstraintAlert;
        if (cellNotification2 != null) {
            cellNotification2.setVisibility((str == null || !(StringsKt.isBlank(str) ^ true)) ? 8 : 0);
        }
        return Unit.INSTANCE;
    }

    private final void setupCell(VMPortfolioAmount component, CellFormItemInputAmount cell, PortfolioConstraintCreation constraint, BigDecimal value) {
        String str;
        PortfolioConstraintCreation.Reason reason;
        String label$default;
        PortfolioConstraintCreation.Reason reason2;
        PortfolioConstraintCreation.Reason reason3;
        Pair<Boolean, String> isValid = component.isValid(constraint, Double.valueOf(cell.getValue().doubleValue()), this.mThresholdType);
        boolean booleanValue = isValid.component1().booleanValue();
        String component2 = isValid.component2();
        cell.setError(!booleanValue);
        String str2 = "";
        if (!booleanValue && (((str = component2) == null || str.length() == 0) && value.doubleValue() < component.getMinAmount(constraint).doubleValue() ? !((reason = constraint.getReason()) == null || (label$default = getReadableAddress.getLabel$default(reason, component.getMinAmount(constraint), null, 2, null)) == null) : !((str == null || str.length() == 0) && value.doubleValue() > component.getMaxAmount(constraint).doubleValue() ? (reason2 = constraint.getReason()) == null || (label$default = getReadableAddress.getLabel$default(reason2, component.getMaxAmount(constraint), null, 2, null)) == null : (reason3 = constraint.getReason()) == null || (label$default = getReadableAddress.getLabel(reason3, value, component2)) == null))) {
            str2 = label$default;
        }
        cell.setAssistiveText(str2);
    }

    private final void onOneTimePersonalChange(VMPortfolioAmount component, CellFormItemInputAmount cell) {
        BigDecimal value = cell.getValue();
        component.setOneTimePersonal(value.doubleValue());
        setupCell(component, cell, component.getOneTimePersonalConstraint(), value);
    }

    private final void onMonthlyPersonalChange(VMPortfolioAmount component, CellFormItemInputAmount cell) {
        BigDecimal value = cell.getValue();
        component.setMonthlyPersonal(value.doubleValue());
        setupCell(component, cell, component.getMonthlyPersonalConstraint(), value);
    }

    private final void onOneTimeEmployerChange(VMPortfolioAmount component, CellFormItemInputAmount cell) {
        BigDecimal value = cell.getValue();
        component.setOneTimeEmployer(value.doubleValue());
        setupCell(component, cell, component.getOneTimeEmployerConstraint(), value);
    }

    private final void onMonthlyEmployerChange(VMPortfolioAmount component, CellFormItemInputAmount cell) {
        BigDecimal value = cell.getValue();
        component.setMonthlyEmployer(value.doubleValue());
        setupCell(component, cell, component.getMonthlyEmployerConstraint(), value);
    }

    private final void onOneTimeTransferChange(VMPortfolioAmount component, CellFormItemInputAmount cell) {
        BigDecimal value = cell.getValue();
        component.setOneTimeTransfer(value.doubleValue());
        setupCell(component, cell, component.getOneTimeTransferConstraint(), value);
    }
}
