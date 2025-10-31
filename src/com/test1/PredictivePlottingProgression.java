package com.test1;

public class PredictivePlottingProgression {
	private Integer progressionFormCode;
	private String formula;
	private boolean realRoot;
	private Integer nthTerm;
	private String hyperBolaCurve;
	private String highestExponent;
	private Integer lowestExponent;
	private Integer meanVariable;
	private String resultSummary;
	private Integer aggragationIndex;
	private String finalExtractLocation;
	private String autoGenModel;
	private String evolvingModel;

	public PredictivePlottingProgression() {

	}

	public PredictivePlottingProgression(Integer progressionFormCode, String formula, boolean realRoot, Integer nthTerm,
			String hyperBolaCurve, String highestExponent, Integer lowestExponent, Integer meanVariable,
			String resultSummary, Integer aggragationIndex, String finalExtractLocation, String autoGenModel,
			String evolvingModel) {
		super();
		this.progressionFormCode = progressionFormCode;
		this.formula = formula;
		this.realRoot = realRoot;
		this.nthTerm = nthTerm;
		this.hyperBolaCurve = hyperBolaCurve;
		this.highestExponent = highestExponent;
		this.lowestExponent = lowestExponent;
		this.meanVariable = meanVariable;
		this.resultSummary = resultSummary;
		this.aggragationIndex = aggragationIndex;
		this.finalExtractLocation = finalExtractLocation;
		this.autoGenModel = autoGenModel;
		this.evolvingModel = evolvingModel;
	}

	public Integer getProgressionFormCode() {
		return progressionFormCode;
	}

	public void setProgressionFormCode(Integer progressionFormCode) {
		this.progressionFormCode = progressionFormCode;
	}

	public String getFormula() {
		return formula;
	}

	public void setFormula(String formula) {
		this.formula = formula;
	}

	public boolean isRealRoot() {
		return realRoot;
	}

	public void setRealRoot(boolean realRoot) {
		this.realRoot = realRoot;
	}

	public Integer getNthTerm() {
		return nthTerm;
	}

	public void setNthTerm(Integer nthTerm) {
		this.nthTerm = nthTerm;
	}

	public String getHyperBolaCurve() {
		return hyperBolaCurve;
	}

	public void setHyperBolaCurve(String hyperBolaCurve) {
		this.hyperBolaCurve = hyperBolaCurve;
	}

	public String getHighestExponent() {
		return highestExponent;
	}

	public void setHighestExponent(String highestExponent) {
		this.highestExponent = highestExponent;
	}

	public Integer getLowestExponent() {
		return lowestExponent;
	}

	public void setLowestExponent(Integer lowestExponent) {
		this.lowestExponent = lowestExponent;
	}

	public Integer getMeanVariable() {
		return meanVariable;
	}

	public void setMeanVariable(Integer meanVariable) {
		this.meanVariable = meanVariable;
	}

	public String getResultSummary() {
		return resultSummary;
	}

	public void setResultSummary(String resultSummary) {
		this.resultSummary = resultSummary;
	}

	public Integer getAggragationIndex() {
		return aggragationIndex;
	}

	public void setAggragationIndex(Integer aggragationIndex) {
		this.aggragationIndex = aggragationIndex;
	}

	public String getFinalExtractLocation() {
		return finalExtractLocation;
	}

	public void setFinalExtractLocation(String finalExtractLocation) {
		this.finalExtractLocation = finalExtractLocation;
	}

	public String getAutoGenModel() {
		return autoGenModel;
	}

	public void setAutoGenModel(String autoGenModel) {
		this.autoGenModel = autoGenModel;
	}

	public String getEvolvingModel() {
		return evolvingModel;
	}

	public void setEvolvingModel(String evolvingModel) {
		this.evolvingModel = evolvingModel;
	}

}
